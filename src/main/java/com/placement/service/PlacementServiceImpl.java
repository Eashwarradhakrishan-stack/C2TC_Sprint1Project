package com.placement.service;

import com.placement.entity.Placement;
import com.placement.repository.PlacementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlacementServiceImpl implements PlacementService {

    @Autowired
    private PlacementRepository repo;

    public Placement savePlacement(Placement placement) {
        return repo.save(placement);
    }

    public List<Placement> getAllPlacements() {
        return repo.findAll();
    }

    public Placement getPlacementById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Placement updatePlacement(Long id, Placement placement) {
        Placement existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setCompanyName(placement.getCompanyName());
            existing.setRole(placement.getRole());
            existing.setLocation(placement.getLocation());
            existing.setSalary(placement.getSalary());
            existing.setEligibility(placement.getEligibility());
            existing.setStatus(placement.getStatus());
            return repo.save(existing);
        }
        return null;
    }

    public void deletePlacement(Long id) {
        repo.deleteById(id);
    }
}
