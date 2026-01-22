package bg.esri.demo.demographics.controller.dto;

import java.time.Instant;

public record StatePopulationDto(String stateName, long population, Instant updatedAt) {}