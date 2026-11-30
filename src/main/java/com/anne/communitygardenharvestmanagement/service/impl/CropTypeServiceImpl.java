package com.anne.communitygardenharvestmanagement.service.impl;

import com.anne.communitygardenharvestmanagement.dto.request.CropTypeDtoRequest;
import com.anne.communitygardenharvestmanagement.dto.respone.CropTypeDto;
import com.anne.communitygardenharvestmanagement.entity.CropType;
import com.anne.communitygardenharvestmanagement.repository.CropTypeRepository;
import com.anne.communitygardenharvestmanagement.service.CropTypeSevice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CropTypeServiceImpl implements CropTypeSevice {
    @Autowired
    private CropTypeRepository cropTypeRepository;
    @Override
    public List<CropTypeDto> getAll() {
        List<CropType> list =cropTypeRepository.findAll();
        return list.stream().map((cropType) ->  {return toDto(cropType);}).toList();
    }

    @Override
    public CropTypeDto create(CropTypeDtoRequest request) {
        CropType cropType = CropType.builder()
                .typeName(request.getTypeName().trim())
                .build();
        CropType saved = cropTypeRepository.save(cropType);
        return toDto(saved);
    }

    private CropTypeDto toDto(CropType cropType){
        return CropTypeDto.builder()
                .id(cropType.getTypeId())
                .name(cropType.getTypeName()).build();
    }
}
