package com.anne.communitygardenharvestmanagement.dto.respone;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CropTypeDto {
    private Integer id;
    private String name;
}
