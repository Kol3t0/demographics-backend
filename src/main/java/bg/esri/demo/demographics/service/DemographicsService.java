package bg.esri.demo.demographics.service;

import bg.esri.demo.demographics.client.ArcgisClient;
import bg.esri.demo.demographics.model.StatePopulationStat;
import bg.esri.demo.demographics.repository.StatePopulationStatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DemographicsService {

    private final ArcgisClient client;
    private final StatePopulationStatRepository repo;

    public DemographicsService(ArcgisClient client, StatePopulationStatRepository repo) {
        this.client = client;
        this.repo = repo;
    }

    @Transactional
    public int refreshStatePopulations() {
        int total = client.fetchTotalCount();
        int pageSize = client.getPageSize();

        Map<String, Long> sums = new HashMap<>();

        for (int offset = 0; offset < total; offset += pageSize) {
            List<Map<String, Object>> features = client.fetchPage(offset);

            for (Map<String, Object> feature : features) {
                @SuppressWarnings("unchecked")
                Map<String, Object> attrs = (Map<String, Object>) feature.get("attributes");

                String state = (String) attrs.get("STATE_NAME");
                Number pop = (Number) attrs.get("POPULATION");

                if (state != null && pop != null) {
                    sums.merge(state, pop.longValue(), Long::sum);
                }
            }
        }

        Instant now = Instant.now();
        for (var entry : sums.entrySet()) {
            String state = entry.getKey();
            Long population = entry.getValue();

            StatePopulationStat row = repo.findByStateNameIgnoreCase(state)
                    .orElseGet(StatePopulationStat::new);

            row.setStateName(state);
            row.setPopulation(population);
            row.setUpdatedAt(now);

            repo.save(row);
        }

        return sums.size();
    }
}