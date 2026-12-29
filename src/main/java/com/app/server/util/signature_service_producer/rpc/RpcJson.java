package com.app.server.util.signature_service_producer.rpc;


import com.app.server.util.signature_service_producer.dto.contract.response.DownloadContractResponseDto;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Locale;

/**
 * ObjectMapper مخصوص پیام‌های RPC. فقط فیلدها را می‌خواند و می‌نویسد
 * (تا متدهایی مثل getPdfBytes سریالایز نشوند) و MultipartFile را پشتیبانی می‌کند.
 * عمداً Bean نیست تا روی JSON بقیه‌ی برنامه اثر نگذارد.
 */
public final class RpcJson {

    private RpcJson() {
    }

    /**
     * فیلد bytes در DTO دانلود قرارداد JsonIgnore دارد، ولی باید از صف رد شود.
     * Lombok این annotation را روی setter هم کپی می‌کند.
     */
    private static final class RpcIntrospector extends JacksonAnnotationIntrospector {

        @Override
        public boolean hasIgnoreMarker(AnnotatedMember member) {
            if (member.getDeclaringClass() == DownloadContractResponseDto.class
                    && member.getName().toLowerCase(Locale.ROOT).endsWith("bytes")) {
                return false;
            }
            return super.hasIgnoreMarker(member);
        }
    }

    public static ObjectMapper mapper() {

        SimpleModule files = new SimpleModule();
        files.addSerializer(MultipartFile.class, new FileSerializer());
        files.addDeserializer(MultipartFile.class, new FileDeserializer());

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.registerModule(files);
        mapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE);
        mapper.setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);
        mapper.setVisibility(PropertyAccessor.CREATOR, JsonAutoDetect.Visibility.DEFAULT);
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        mapper.setAnnotationIntrospector(new RpcIntrospector());
        return mapper;
    }

    private static final class FileSerializer extends JsonSerializer<MultipartFile> {

        @Override
        public void serialize(MultipartFile file, JsonGenerator json, SerializerProvider provider)
                throws IOException {
            json.writeStartObject();
            json.writeStringField("name", file.getName());
            json.writeStringField("originalFilename", file.getOriginalFilename());
            json.writeStringField("contentType", file.getContentType());
            json.writeBinaryField("bytes", file.getBytes());
            json.writeEndObject();
        }
    }

    private static final class FileDeserializer extends JsonDeserializer<MultipartFile> {

        @Override
        public MultipartFile deserialize(JsonParser parser, DeserializationContext context)
                throws IOException {
            JsonNode node = parser.readValueAsTree();
            return new ByteArrayMultipartFile(
                    node.path("name").asText(null),
                    node.path("originalFilename").asText(null),
                    node.path("contentType").asText(null),
                    node.path("bytes").binaryValue()
            );
        }
    }
}
