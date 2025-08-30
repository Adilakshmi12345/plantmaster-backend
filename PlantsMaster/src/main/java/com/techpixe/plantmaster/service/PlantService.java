package com.techpixe.plantmaster.service;

import java.util.Map;
import java.util.Optional;

import com.techpixe.plantmaster.dto.PaginatedResponse;
import com.techpixe.plantmaster.dto.PaginationRequest;
import com.techpixe.plantmaster.entity.Plants;

public interface PlantService {

	Map<String, String> createPlant(Plants plant);

	PaginatedResponse<Plants> getAllPlants(PaginationRequest paginationRequest);

	Optional<Plants> getPlantById(Long id);

	PaginatedResponse<Plants> searchPlants(String keyword, PaginationRequest paginationRequest);

	boolean updatePlantsData();

}
