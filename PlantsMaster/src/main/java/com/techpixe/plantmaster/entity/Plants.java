package com.techpixe.plantmaster.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "plants")
public class Plants {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String plantName;
	private String scientificName;
	private String plantOrigin;
	private String bestLandSuitableCondition;
	private String plantType;
	private String plantLifeSpan;
	private String plantsGeoConditions;
	private String plantWeatherConditions;
	private String minHeight;
	private String maxHeight;
	private String givesFruits;
	private String givesFlowers;
	private String fruitColor;
	private String flowerColor;
	private String leafType;
	private String leafSize;
	private String leafColor;
	private String waterRequirement;
	private String waterAbsorptionRate;
	private String transpirationRate;
	private String droughtTolerance;
	@Column(name = "plant_description", columnDefinition = "LONGTEXT")
	private String plantDescription;
	private String imageLink;
	private String lightRequirement;
	private String soilMix;
	private String plantsQty;
	private String plantsPresentHeight;
	private String bagSize;

}
