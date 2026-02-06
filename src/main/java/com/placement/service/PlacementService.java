package com.placement.service;

import com.placement.entity.Placement;
import java.util.List;

public interface PlacementService {
    Placement savePlacement(Placement placement);
    List<Placement> getAllPlacements();
    Placement getPlacementById(Long id);
    Placement updatePlacement(Long id, Placement placement);
    void deletePlacement(Long id);
}
