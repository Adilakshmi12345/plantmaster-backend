package com.techpixe.plantmaster.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.techpixe.plantmaster.entity.Plants;

public interface PlantRepository extends JpaRepository<Plants, Long> {
	@Query("SELECT p FROM Plants p WHERE " + "LOWER(p.plantName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR "
			+ "LOWER(p.scientificName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	Page<Plants> searchPlants(String keyword, Pageable pageable);

}
