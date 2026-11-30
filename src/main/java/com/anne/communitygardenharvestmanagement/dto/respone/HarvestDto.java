package com.anne.communitygardenharvestmanagement.dto.respone;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class HarvestDto {
    private Integer id;
    private String code;
    private String name;
    private String cropType;
    private double quantity;
    private LocalDate date;
    private String status;
}
