package com.app.server.util.signature_service_producer.rpc;


import com.app.server.exception.AppBadRequestException;
import com.app.server.exception.AppConflicException;
import com.app.server.exception.AppForbiddenException;
import com.app.server.exception.AppInternalException;
import com.app.server.util.signature_service_producer.dto.RpcResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class RabbitRpcClient implements DisposableBean {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper = RpcJson.mapper();
    private final long timeoutMillis;

    public RabbitRpcClient(ConnectionFactory connectionFactory,
                           @Value("${signature.rpc.timeout-millis:60000}") long timeoutMillis) {
        this.timeoutMillis = timeoutMillis;
        // Dedicated template; the application's own RabbitTemplate stays untouched
        this.rabbitTemplate = new RabbitTemplate(connectionFactory);
        this.rabbitTemplate.setMessageConverter(new Jackson2JsonMessageConverter(objectMapper));
        this.rabbitTemplate.setReplyTimeout(timeoutMillis);
    }

    // Stops the dedicated template on shutdown
    @Override
    public void destroy() {
        rabbitTemplate.stop();
    }

    // Sends an RPC request and converts the reply to the requested type
    public <T> T call(String queue, Object request, Class<T> responseType) {

        RpcResponse<JsonNode> reply = rabbitTemplate.convertSendAndReceiveAsType(
                QueueNames.EXCHANGE,
                queue,
                request,
                message -> {
                    // Do not execute a request that nobody is waiting for anymore
                    message.getMessageProperties().setExpiration(String.valueOf(timeoutMillis));
                    return message;
                },
                new ParameterizedTypeReference<RpcResponse<JsonNode>>() {
                }
        );

        if (reply == null) {
            throw new AppInternalException("پاسخی از صف " + queue + " دریافت نشد (timeout)");
        }

        if (!reply.success()) {
            throw toException(reply);
        }

        try {
            return objectMapper.treeToValue(reply.data(), responseType);
        } catch (Exception e) {
            throw new AppInternalException("خواندن پاسخ صف " + queue + " ناموفق بود: " + e.getMessage());
        }
    }

    // Maps a remote error type to a local exception
    private RuntimeException toException(RpcResponse<JsonNode> reply) {

        return switch (Objects.requireNonNullElse(reply.errorType(), "")) {
            case "AppBadRequestException", "IllegalArgumentException" ->
                    new AppBadRequestException(reply.message());
            case "AppConflictException" -> new AppConflicException(reply.message());
            case "AppForbidenException" -> new AppForbiddenException(reply.message());
            default -> new AppInternalException(reply.message());
        };
    }
}