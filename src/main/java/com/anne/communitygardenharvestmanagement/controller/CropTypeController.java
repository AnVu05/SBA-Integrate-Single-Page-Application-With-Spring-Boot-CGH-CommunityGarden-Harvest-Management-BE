package com.anne.communitygardenharvestmanagement.controller;

import com.anne.communitygardenharvestmanagement.dto.request.CropTypeDtoRequest;
import com.anne.communitygardenharvestmanagement.dto.respone.CropTypeDto;
import com.anne.communitygardenharvestmanagement.dto.respone.ResponeDto;
import com.anne.communitygardenharvestmanagement.service.CropTypeSevice;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/croptype/v1")
@AllArgsConstructor
@CrossOrigin({"https://sba-integrate-single-page-applicati.vercel.app", "http://localhost:5173"})
public class CropTypeController {
    private final CropTypeSevice cropTypeService;

    @GetMapping
    public ResponseEntity<ResponeDto> getAllCropTypes() {
        List<CropTypeDto> list = cropTypeService.getAll();
        return ResponseEntity.ok(ResponeDto.builder()
                .data(Optional.ofNullable(list))
                .message("Get all successfully!!!").build());
    }

    @PostMapping("/create")
    public ResponseEntity<ResponeDto> create(@Valid @RequestBody CropTypeDtoRequest request){
        CropTypeDto created = cropTypeService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ResponeDto.builder()
                .data(Optional.ofNullable(created))
                .message("Create successfully!!!").build());
    }
}
