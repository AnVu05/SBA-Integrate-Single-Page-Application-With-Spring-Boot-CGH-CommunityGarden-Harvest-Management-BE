package com.anne.communitygardenharvestmanagement.controller;


import com.anne.communitygardenharvestmanagement.dto.request.HarvestDtoRequest;
import com.anne.communitygardenharvestmanagement.dto.respone.HarvestDto;
import com.anne.communitygardenharvestmanagement.dto.respone.ResponeDto;
import com.anne.communitygardenharvestmanagement.entity.Harvest;
import com.anne.communitygardenharvestmanagement.service.HarvestService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/harvest/v1")
@AllArgsConstructor
@CrossOrigin({"https://sba-integrate-single-page-applicati.vercel.app", "http://localhost:5173"})
public class HarvestController {
    private final HarvestService harvestService;

    @GetMapping
    public ResponseEntity<ResponeDto> getAll(){
        try{
            List<HarvestDto> list = harvestService.getAll();
            return ResponseEntity.ok(ResponeDto.builder()
                    .data(Optional.ofNullable(list))
                    .message("Get all successfully!!!").build());
        } catch (Exception e) {
            return ResponseEntity.ok().body(ResponeDto.builder()
                    .message(e.getMessage()).build());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponeDto> delete(@PathVariable Integer id){
        harvestService.delete(id);
        return ResponseEntity.ok(ResponeDto.builder()
                .data(Optional.ofNullable(null))
                .message("Delete successfully!!!").build());
    }

    @PostMapping("/create")
    public ResponseEntity<ResponeDto> create(@Valid @RequestBody HarvestDtoRequest newHarvest){
        try{
            HarvestDto harvest = harvestService.create(newHarvest);
            return ResponseEntity.status(HttpStatus.CREATED).body(ResponeDto.builder()
                    .data(Optional.ofNullable(harvest))
                    .message("Create successfully!!!").build());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(ResponeDto.builder()
                    .data(Optional.of(Map.of("code", e.getMessage())))
                    .build());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponeDto> getById(@PathVariable Integer id){
        HarvestDto harvest = harvestService.getHarvestById(id);
        return ResponseEntity.ok(ResponeDto.builder()
                .data(Optional.ofNullable(harvest))
                .message("Get harvest by id successfully!!!").build());
    }

    @GetMapping("/search")
    public ResponseEntity<ResponeDto> searchByName(@RequestParam(defaultValue = "") String keyword){
        try{
            List<HarvestDto> list = harvestService.getListByName(keyword);
            return ResponseEntity.ok(ResponeDto.builder()
                    .data(Optional.ofNullable(list))
                    .message("search by name successfully!!!").build());
        } catch (Exception e) {
            return ResponseEntity.ok().body(ResponeDto.builder()
                    .message(e.getMessage()).build());
        }

    }
}
