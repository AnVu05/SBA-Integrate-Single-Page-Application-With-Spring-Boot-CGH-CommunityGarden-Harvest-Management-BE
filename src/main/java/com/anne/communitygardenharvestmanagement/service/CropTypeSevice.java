package com.anne.communitygardenharvestmanagement.service;

import com.anne.communitygardenharvestmanagement.dto.respone.CropTypeDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CropTypeSevice {
   public List<CropTypeDto> getAll();
}
