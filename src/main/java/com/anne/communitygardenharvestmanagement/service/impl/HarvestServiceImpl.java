package com.anne.communitygardenharvestmanagement.service.impl;

import com.anne.communitygardenharvestmanagement.dto.request.HarvestDtoRequest;
import com.anne.communitygardenharvestmanagement.dto.respone.HarvestDto;
import com.anne.communitygardenharvestmanagement.entity.CropType;
import com.anne.communitygardenharvestmanagement.entity.Harvest;
import com.anne.communitygardenharvestmanagement.repository.CropTypeRepository;
import com.anne.communitygardenharvestmanagement.repository.HarvestRepository;
import com.anne.communitygardenharvestmanagement.service.HarvestService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class HarvestServiceImpl implements HarvestService {
    private final HarvestRepository harvestRepository;
    private final CropTypeRepository cropTypeRepository;
    @Override
    public List<HarvestDto> getAll() {
        List<Harvest> list = harvestRepository.findAllByOrderByDateDesc();
        if(list.isEmpty()) {
            throw new IllegalArgumentException("No records found");
        }
        return list.stream().map(this::toDto).toList();
    }

    @Override
    public void delete(Integer id) {
        harvestRepository.deleteById(id);
    }

    @Override
    public HarvestDto create(HarvestDtoRequest newHarvest) {
        Harvest newRecord;
        if(harvestRepository.findByCode(newHarvest.getCode()) != null){
            throw new IllegalArgumentException("Code already exists!!!");
        }else{
            newRecord = harvestRepository.save(toEntity(newHarvest));
        }
        return toDto(newRecord);
    }

    @Override
    public HarvestDto getHarvestById(Integer id) {
        Harvest harvest = harvestRepository.findById(id).orElse(null);
        return toDto(harvest);
    }

    @Override
    public List<HarvestDto> getListByName(String keyword) {
        List<Harvest> list = harvestRepository.findByNameContainingIgnoreCaseOrderByDateDesc(keyword);
        if(list.isEmpty()) {
            throw new IllegalArgumentException("No records found");
        }
        return list.stream().map((harvest -> toDto(harvest))).toList();
    }

//    private HarvestDto toDtoRespone(HarvestDtoRequest newHarvest) {
//        return HarvestDto.builder()
//                .code(newHarvest.getCode())
//                .name(newHarvest.getName())
//                .cropType(toCropType(newHarvest.getCropType()).getTypeName())
//                .quantity(newHarvest.getQuantity())
//                .date(newHarvest.getDate())
//                .status(mapStatus(newHarvest.getStatus()))
//                .build();
//    }

    private Harvest toEntity(HarvestDtoRequest newHarvest) {
        return Harvest.builder()
                .code(newHarvest.getCode())
                .name(newHarvest.getName())
                .cropTypeId(toCropType(newHarvest.getCropType()))
                .quantity(newHarvest.getQuantity())
                .date(newHarvest.getDate())
                .status(newHarvest.getStatus()).build();
    }

    private CropType toCropType(Integer cropType) {
        return cropTypeRepository.findById(cropType).orElse(null);
    }

    private HarvestDto toDto (Harvest harvest) {
        return HarvestDto.builder()
                .id(harvest.getId())
                .code(harvest.getCode())
                .name(harvest.getName())
                .cropType(harvest.getCropTypeId().getTypeName())
                .quantity(harvest.getQuantity())
                .date(harvest.getDate())
                .status(mapStatus(harvest.getStatus()))
                .build();
    }

    private String mapStatus(String status) {
        return switch (status) {
            case "DR" -> "Draft";
            case "PL" -> "Planned";
            case "CF" -> "Confirmed";
            default -> "";
        };
    }
}
