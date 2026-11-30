package com.anne.communitygardenharvestmanagement.controller;

import com.anne.communitygardenharvestmanagement.dto.respone.CropTypeDto;
import com.anne.communitygardenharvestmanagement.dto.respone.ResponeDto;
import com.anne.communitygardenharvestmanagement.service.CropTypeSevice;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/croptype/v1")
@AllArgsConstructor
@CrossOrigin("http://localhost:5173/")
public class CropTypeController {
    private final CropTypeSevice cropTypeService;
    @GetMapping
    public ResponseEntity<ResponeDto> getAllCropTypes(){
        List<CropTypeDto> list = cropTypeService.getAll();
        return ResponseEntity.ok(ResponeDto.builder()
                .data(Optional.ofNullable(list))
                .message("Get all successfully!!!").build());
    }
}
