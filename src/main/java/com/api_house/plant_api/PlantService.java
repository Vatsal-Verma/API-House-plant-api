package com.api_house.plant_api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class PlantService {

    private static final Logger LOGGER = Logger.getLogger(PlantService.class.getName());
    private final ObjectMapper mapper;
    private List<Plant> plants = Collections.emptyList();

    public PlantService() {
        this.mapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    @PostConstruct
    public void init() {
        try {
            ClassPathResource resource = new ClassPathResource("plant.json");
            if (!resource.exists()) {
                LOGGER.severe("plant.json file not found in classpath");
                return;
            }
            
            plants = mapper.readValue(
                    resource.getInputStream(),
                    new TypeReference<List<Plant>>() {}
            );
            
            if (plants == null || plants.isEmpty()) {
                LOGGER.warning("No plants loaded from JSON file");
                plants = Collections.emptyList();
            } else {
                LOGGER.info("Successfully loaded " + plants.size() + " plants from JSON file.");
            }
        } catch (IOException e) {
            LOGGER.severe("Failed to load plant.json: " + e.getMessage());
            plants = Collections.emptyList();
        }
    }
    
    public List<Plant> getAllPlants() {
        return plants;
    }

    public Plant getPlantByName(String name) {
        return plants.stream()
                .filter(c -> c.getCommonName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public List<Plant> getPlantByType(String type) {
        return plants.stream()
                .filter(c -> c.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    
    public List<Plant> getEdible() {
        return plants.stream()
                .filter(p -> Boolean.TRUE.equals(p.getEdible()))
                .collect(Collectors.toList());
    }
}

