package bg.esri.demo.demographics.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class RefreshScheduler {

    private final DemographicsService service;

    public RefreshScheduler(DemographicsService service) {
        this.service = service;
    }

    @Scheduled(fixedDelayString = "${demo.refresh.fixed-delay-ms:3600000}")
    public void refresh() {
        int states = service.refreshStatePopulations();
        System.out.println("Scheduled refresh done. States updated: " + states);
    }
}