package com.anne.communitygardenharvestmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Harvest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "batch_id", nullable = false)
    private Integer id;
    @Column(name = "batch_code", length = 6, unique = true)
    private String code;
    @Column(name = "batch_name", length = 255)
    private String name;
    @ManyToOne
    @JoinColumn(name = "typeId")
    private CropType cropTypeId;
    @Column(name = "quantity_kg", columnDefinition = "decimal(10,2)")
    private double quantity;
    @Column(name = "harvest_date", columnDefinition = "date")
    private LocalDate date;
    @Column(name = "status", length = 10)
    private String status;
}
