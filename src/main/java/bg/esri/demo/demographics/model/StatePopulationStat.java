package bg.esri.demo.demographics.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(
        name = "state_population_stats",
        uniqueConstraints = @UniqueConstraint(columnNames = "stateName")
)

public class StatePopulationStat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String stateName;

    @Column(nullable = false)
    private Long population;

    @Column(nullable = false)
    private Instant updatedAt;

    public Long getId() { return id; }

    public String getStateName() { return stateName; }
    public void setStateName(String stateName) { this.stateName = stateName; }

    public Long getPopulation() { return population; }
    public void setPopulation(Long population) { this.population = population; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}