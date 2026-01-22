package bg.esri.demo.demographics.controller;

import bg.esri.demo.demographics.controller.dto.StatePopulationDto;
import bg.esri.demo.demographics.repository.StatePopulationStatRepository;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    private final StatePopulationStatRepository repo;

    public StatsController(StatePopulationStatRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<StatePopulationDto> get(@RequestParam(required = false) String state) {

        var rows = (state == null || state.isBlank())
                ? repo.findAll(Sort.by("stateName").ascending())
                : repo.findByStateNameIgnoreCaseContaining(state);

        return rows.stream()
                .map(r -> new StatePopulationDto(r.getStateName(), r.getPopulation(), r.getUpdatedAt()))
                .toList();
    }
}