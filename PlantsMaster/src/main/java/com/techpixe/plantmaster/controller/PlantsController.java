package com.techpixe.plantmaster.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.techpixe.plantmaster.dto.PaginatedResponse;
import com.techpixe.plantmaster.dto.PaginationRequest;
import com.techpixe.plantmaster.entity.Plants;
import com.techpixe.plantmaster.service.PlantService;

@RestController
@RequestMapping("/api/plants")
public class PlantsController {
	@Autowired
	private PlantService plantService;

	@PostMapping("/create")
	public ResponseEntity<Map<String, Object>> createPlant(@RequestBody Plants plant) {
		try {
			Map<String, String> response = plantService.createPlant(plant);
			Map<String, Object> result = new HashMap<>();
			result.put("success", true);
			result.put("message", "Plant created successfully");
			result.put("response", 1); // Assuming '1' indicates success

			return ResponseEntity.ok(result);
		} catch (Exception e) {
			Map<String, Object> errorResponse = new HashMap<>();
			errorResponse.put("status", "409");
			errorResponse.put("message", "Unhandled exception: " + e.getMessage());

			return ResponseEntity.status(409).body(errorResponse);
		}
	}

	 @GetMapping("/sheet/data")
	    public ResponseEntity<Map<String, Object>> fetchPlantsData() {
		 plantService.updatePlantsData();
	        
	        Map<String, Object> response = new HashMap<>();
	        
	        response.put("success", true);
	        response.put("message", "data added to the database successfully");
	        response.put("response", 1);  

	        return ResponseEntity.ok(response);
	    }

	 @PostMapping("/all")
	 public PaginatedResponse<Plants> getAllPlants(@RequestBody PaginationRequest paginationRequest) {
	     try {
	         return plantService.getAllPlants(paginationRequest);
	     } catch (Exception e) {
	         // In case of failure, return failure response with appropriate message
	         PaginatedResponse<Plants> errorResponse = new PaginatedResponse<>(null, 0, 0, "failure",
	                 "Error fetching plants: " + e.getMessage());
	         return errorResponse;
	     }
	 }


	@GetMapping("/{id}")
	public ResponseEntity<?> getPlantById(@PathVariable Long id) {
		Optional<Plants> plant = plantService.getPlantById(id);
		if (plant.isPresent()) {
			return ResponseEntity.ok(plant.get());
		} else {
			Map<String, Object> errorResponse = new HashMap<>();
			errorResponse.put("status", "404");
			errorResponse.put("message", "Plant not found");

			return ResponseEntity.status(404).body(errorResponse);
		}
	}

	 @PostMapping("/search")
	    public ResponseEntity<PaginatedResponse<Plants>> searchPlants(
	            @RequestParam String keyword,
	            @RequestBody PaginationRequest paginationRequest) {
	        try {
	            PaginatedResponse<Plants> response = plantService.searchPlants(keyword, paginationRequest);
	            return ResponseEntity.ok(response);
	        } catch (Exception e) {
	            return ResponseEntity.status(409).body(new PaginatedResponse<>(
	                    null, 0, 0, "409", "Search error: " + e.getMessage()
	            ));
	        }
	    }

}
