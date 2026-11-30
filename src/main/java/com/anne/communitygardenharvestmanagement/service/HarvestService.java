package com.anne.communitygardenharvestmanagement.service;

import com.anne.communitygardenharvestmanagement.dto.request.HarvestDtoRequest;
import com.anne.communitygardenharvestmanagement.dto.respone.HarvestDto;

import java.util.List;

public interface HarvestService {
    public List<HarvestDto> getAll();

    public void delete(Integer id);

    public HarvestDto create(HarvestDtoRequest newHarvest);

    public HarvestDto getHarvestById(Integer id);

    public List<HarvestDto> getListByName(String keyword);
}
