package bg.esri.demo.demographics.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class ArcgisClient {

    private final RestClient restClient;
    private final int pageSize;

    public ArcgisClient(
            RestClient.Builder builder,
            @Value("${demo.arcgis.base-url}") String baseUrl,
            @Value("${demo.arcgis.page-size}") int pageSize
    ) {
        this.restClient = builder.baseUrl(baseUrl).build();
        this.pageSize = pageSize;
    }

    public int fetchTotalCount() {
        Map<?, ?> response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("where", "1=1")
                        .queryParam("returnCountOnly", "true")
                        .queryParam("f", "pjson")
                        .build())
                .retrieve()
                .body(Map.class);

        return ((Number) response.get("count")).intValue();
    }

    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> fetchPage(int offset) {
        Map<?, ?> response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("where", "1=1")
                        .queryParam("outFields", "POPULATION,STATE_NAME")
                        .queryParam("returnGeometry", "false")
                        .queryParam("orderByFields", "OBJECTID")
                        .queryParam("resultOffset", offset)
                        .queryParam("resultRecordCount", pageSize)
                        .queryParam("f", "pjson")
                        .build())
                .retrieve()
                .body(Map.class);

        return (List<Map<String, Object>>) response.get("features");
    }

    public int getPageSize() {
        return pageSize;
    }
}