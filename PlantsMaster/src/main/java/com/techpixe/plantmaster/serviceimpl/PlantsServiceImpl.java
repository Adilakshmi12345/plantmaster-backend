package com.techpixe.plantmaster.serviceimpl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.techpixe.plantmaster.dto.PaginatedResponse;
import com.techpixe.plantmaster.dto.PaginationRequest;
import com.techpixe.plantmaster.entity.Plants;
import com.techpixe.plantmaster.repository.PlantRepository;
import com.techpixe.plantmaster.service.PlantService;

@Service
public class PlantsServiceImpl implements PlantService {
	@Autowired
	private PlantRepository plantRepository;
	@Autowired
	private GoogleSheetsService googleSheetsService;

	public Map<String, String> createPlant(Plants plant) {
		plantRepository.save(plant);
		Map<String, String> response = new HashMap<>();
		response.put("message", "Plant created successfully");
		return response;
	}

	public PaginatedResponse<Plants> getAllPlants(PaginationRequest paginationRequest) {
		Pageable pageable = PageRequest.of(paginationRequest.getPage(), paginationRequest.getSize());
		Page<Plants> plantPage = plantRepository.findAll(pageable);

		return new PaginatedResponse<>(plantPage.getContent(), plantPage.getTotalElements(), plantPage.getTotalPages(),
				"success", "Plants fetched successfully");
	}

	public Optional<Plants> getPlantById(Long id) {
		return plantRepository.findById(id);
	}

	public PaginatedResponse<Plants> searchPlants(String keyword, PaginationRequest paginationRequest) {
		Pageable pageable = PageRequest.of(paginationRequest.getPage(), paginationRequest.getSize());
		Page<Plants> plantPage = plantRepository.searchPlants(keyword, pageable);
		if (plantPage.isEmpty()) {
			return new PaginatedResponse<>(null, 0, 0, "404", "No plant found");
		}

		return new PaginatedResponse<>(plantPage.getContent(), plantPage.getTotalElements(), plantPage.getTotalPages(),
				"200", "Search successful");
	}

	public boolean updatePlantsData() {
		try {
			List<List<Object>> sheetData = googleSheetsService.getDataFromSheet();

			if (sheetData == null || sheetData.isEmpty()) {
				return false;
			}

			List<Plants> plantList = new ArrayList<>();
			int rowNumber = 0;

			for (List<Object> row : sheetData) {
				if (rowNumber == 0) {
					rowNumber++;
					continue; // Skip header row
				}

				Plants plant = new Plants();

				plant.setPlantName(getStringValue(row, 0));
				plant.setScientificName(getStringValue(row, 1));
				plant.setPlantOrigin(getStringValue(row, 2));
				plant.setBestLandSuitableCondition(getStringValue(row, 3));
				plant.setPlantType(getStringValue(row, 4));
				plant.setPlantLifeSpan(getStringValue(row, 5));
				plant.setPlantsGeoConditions(getStringValue(row, 6));
				plant.setPlantWeatherConditions(getStringValue(row, 7));
				plant.setMinHeight(getStringValue(row, 8));
				plant.setMaxHeight(getStringValue(row, 9));

				// Converts "Yes"/"No" to "true"/"false" (String)
				plant.setGivesFruits(getBooleanStringValue(row, 10));
				plant.setFruitColor(getStringValue(row, 11));
				plant.setGivesFlowers(getBooleanStringValue(row, 12));
				plant.setFlowerColor(getStringValue(row, 13));

				plant.setLeafType(getStringValue(row, 14));
				plant.setLeafSize(getStringValue(row, 15));
				plant.setLeafColor(getStringValue(row, 16));
				plant.setWaterRequirement(getStringValue(row, 17));
				plant.setWaterAbsorptionRate(getStringValue(row, 18));
				plant.setTranspirationRate(getStringValue(row, 19));
				plant.setDroughtTolerance(getStringValue(row, 20));

				plant.setPlantDescription(getStringValue(row, 21));
				plant.setImageLink(getStringValue(row, 22));
				plant.setLightRequirement(getStringValue(row, 23));
				plant.setSoilMix(getStringValue(row, 24));

				plant.setPlantsQty(getStringValue(row, 25));
				plant.setPlantsPresentHeight(getStringValue(row, 26));
				plant.setBagSize(getStringValue(row, 27));

				plantList.add(plant);
			}

			plantRepository.saveAll(plantList);
			return true;

		} catch (IOException e) {
			e.printStackTrace();
			return false;
		}
	}

	private String getStringValue(List<Object> row, int index) {
		return (row.size() > index && row.get(index) != null) ? row.get(index).toString() : "";
	}

	private String getBooleanStringValue(List<Object> row, int index) {
		if (row.size() > index && row.get(index) != null) {
			String value = row.get(index).toString().trim().toLowerCase();
			return value.equals("yes") || (!value.equals("0") && !value.equals("no")) ? "yes" : "no";
		}
		return "false";
	}

	private Integer getIntValue(List<Object> row, int index) {
		if (row.size() > index && row.get(index) != null) {
			String value = row.get(index).toString().trim();
			return value.isEmpty() ? null : Integer.parseInt(value);
		}
		return null;
	}

}
