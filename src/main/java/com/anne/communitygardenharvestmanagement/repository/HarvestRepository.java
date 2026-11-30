package com.anne.communitygardenharvestmanagement.repository;

import com.anne.communitygardenharvestmanagement.entity.Harvest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HarvestRepository extends JpaRepository<Harvest, Integer> {
    public List<Harvest> findAllByOrderByDateDesc();
    public Harvest findByCode(String code);
    public List<Harvest> findByNameContainingIgnoreCaseOrderByDateDesc(String keyword);
}
