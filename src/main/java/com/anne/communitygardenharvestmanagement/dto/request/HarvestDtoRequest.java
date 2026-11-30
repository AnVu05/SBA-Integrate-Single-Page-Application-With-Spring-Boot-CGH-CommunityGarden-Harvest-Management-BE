package com.anne.communitygardenharvestmanagement.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class HarvestDtoRequest {
    @Pattern(regexp = "^[A-Z]{3}\\d{3}$", message = "Three uppercase letter followed by three digits")
    private String code;
    @Pattern(regexp = "^(\\S(.*\\S)?)?$", message = "No space both side")
    private String name;
    private Integer cropType;
    @Min(value = 1, message = "Must be a number greater than 0")
    private double quantity;
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate date;
    private String status;
}
