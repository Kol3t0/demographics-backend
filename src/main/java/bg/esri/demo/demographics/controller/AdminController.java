package bg.esri.demo.demographics.controller;

import bg.esri.demo.demographics.service.DemographicsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final DemographicsService service;

    public AdminController(DemographicsService service) {
        this.service = service;
    }

    @PostMapping("/refresh")
    public ResponseEntity<String> refresh() {
        int states = service.refreshStatePopulations();
        return ResponseEntity.ok("Refreshed populations for " + states + " states");
    }
}