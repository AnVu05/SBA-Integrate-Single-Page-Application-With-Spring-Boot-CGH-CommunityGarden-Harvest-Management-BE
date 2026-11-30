package com.anne.communitygardenharvestmanagement.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CropTypeDtoRequest {
    @NotBlank(message = "Type name must not be blank")
    private String typeName;
}
