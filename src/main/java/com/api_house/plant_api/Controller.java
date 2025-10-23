package com.api_house.plant_api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api")
@CrossOrigin("*")
public class Controller {
    
    @Autowired
    private PlantService plant;

    @GetMapping("/getAllPlants")
    public List<Plant> getAllPlants() {
        return plant.getAllPlants();
    }

    @GetMapping("/getPlantByName/{common_name}")
    public Plant getPlantByName(@PathVariable String common_name) {
        return plant.getPlantByName(common_name);
    }

    @GetMapping("/getPlantsByType/{type}")
    public List<Plant> getPlantByType(@PathVariable String type) {
        return plant.getPlantByType(type);
    }

    @GetMapping("/getEdiblePlants")
    public List<Plant> getEdible() {
        return plant.getEdible();
    }



}
