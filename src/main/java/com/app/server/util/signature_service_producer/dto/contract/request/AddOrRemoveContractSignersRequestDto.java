package com.app.server.util.signature_service_producer.dto.contract.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AddOrRemoveContractSignersRequestDto {
    @NotBlank(message = "شناسه شرکت نمی‌تواند خالی باشد")
    private String companyId;

    @NotBlank(message = "شناسه قرارداد نمی‌تواند خالی باشد")
    private String contractId;

    @NotNull(message = "لیست شناسه امضاکنندگان الزامی است.")
    @NotEmpty(message = "حداقل یک امضاکننده باید انتخاب شود.")
    @Size(min = 1, message = "حداقل یک امضاکننده باید انتخاب شود.")
    private List<
            @NotBlank(message = "شناسه امضاکننده نمی‌تواند خالی باشد.")
                    String
            > signerIds;
}
