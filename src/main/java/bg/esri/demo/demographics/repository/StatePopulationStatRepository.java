package bg.esri.demo.demographics.repository;

import bg.esri.demo.demographics.model.StatePopulationStat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StatePopulationStatRepository extends JpaRepository<StatePopulationStat, Long> {

    Optional<StatePopulationStat> findByStateNameIgnoreCase(String stateName);

    List<StatePopulationStat> findByStateNameIgnoreCaseContaining(String state);
}