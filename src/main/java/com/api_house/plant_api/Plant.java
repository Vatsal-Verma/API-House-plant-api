package com.api_house.plant_api;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class Plant {

   private Long id;
    private String type;
    
    @JsonProperty("common_name")
    private String commonName;
    
    @JsonProperty("scientific_name")
    private String scientificName;
    
    @JsonProperty("avg_height_cm")
    private Integer avgHeightCm;
    
    private String family;
    private String origin;
    
    @JsonProperty("bloom, bloom_time")
    private String bloomTime;
    
    private Boolean edible;
    private String light;
    private String water;
    private String soil;
    private String description;

    // public Long getId() {
    //     return id;
    // }

    // public String getCommonName() {
    //     return common_name;
    // }

    // public String getScientificName() {
    //     return scientific_name;
    // }

    // public String getFamily() {
    //     return family;
    // }

    // public String getType() {
    //     return type;
    // }

    // public String getOrigin() {
    //     return origin;
    // }

    // public Integer getAvgHeightCm() {
    //     return avg_height_cm;
    // }

    // public String getLight() {
    //     return light;
    // }

    // public String getWater() {
    //     return water;
    // }

    // public String getSoil() {
    //     return soil;
    // }

    // public String getBloomTime() {
    //     return bloom_time;
    // }

    // public Boolean getEdible() {
    //     return edible;
    // }

    // public String getDescription() {
    //     return description;
    // }

    // public void setId(Long id) {
    //     this.id = id;
    // }

    // public void setCommonName(String common_name) {
    //     this.common_name = common_name;
    // }

    // public void setScientificName(String scientific_name) {
    //     this.scientific_name = scientific_name;
    // }

    // public void setFamily(String family) {
    //     this.family = family;
    // }

    // public void setType(String type) {
    //     this.type = type;
    // }

    // public void setOrigin(String origin) {
    //     this.origin = origin;
    // }

    // public void setAvgHeightCm(Integer avg_height_cm) {
    //     this.avg_height_cm = avg_height_cm;
    // }

    // public void setLight(String light) {
    //     this.light = light;
    // }

    // public void setWater(String water) {
    //     this.water = water;
    // }

    // public void setSoil(String soil) {
    //     this.soil = soil;
    // }

    // public void setBloomTime(String bloom_time) {
    //     this.bloom_time = bloom_time;
    // }

    // public void setEdible(Boolean edible) {
    //     this.edible = edible;
    // }

    // public void setDescription(String description) {
    //     this.description = description;
    // }
}
