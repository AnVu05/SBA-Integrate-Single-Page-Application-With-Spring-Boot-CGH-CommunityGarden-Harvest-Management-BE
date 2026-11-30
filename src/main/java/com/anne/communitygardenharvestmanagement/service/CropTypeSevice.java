package com.anne.communitygardenharvestmanagement.service;

import com.anne.communitygardenharvestmanagement.dto.request.CropTypeDtoRequest;
import com.anne.communitygardenharvestmanagement.dto.respone.CropTypeDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CropTypeSevice {
   public List<CropTypeDto> getAll();
   public CropTypeDto create(CropTypeDtoRequest request);
}
