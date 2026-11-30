package com.anne.communitygardenharvestmanagement.dto.respone;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Optional;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ResponeDto {
    private Optional<Object> data;
    private String message;
}
