package ch.hakimdev.assurance.controller;

import ch.hakimdev.assurance.repository.InsurancePlanRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class InsurancePlanControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private InsurancePlanRepository planRepository;

    private String url(String path) {
        return "http://localhost:" + port + path;
    }

    @Test
    void listPlans_returnsSeededData() {
        ResponseEntity<String> response = restTemplate.getForEntity(url("/api/plans"), String.class);
        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(planRepository.count()).isGreaterThanOrEqualTo(15);
        assertThat(response.getBody()).contains("monthlyPremium");
    }

    @Test
    void listPlans_filterByCanton_returnsOnlyMatchingCanton() {
        ResponseEntity<String> response = restTemplate.getForEntity(url("/api/plans?canton=GE"), String.class);
        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).doesNotContain("\"canton\":\"VD\"");
    }

    @Test
    void getPlan_unknownId_returns404() {
        ResponseEntity<String> response = restTemplate.getForEntity(url("/api/plans/999999"), String.class);
        assertThat(response.getStatusCode().value()).isEqualTo(404);
    }

    @Test
    void comparePlans_withValidIds_returnsThem() {
        Long firstId = planRepository.findAll().get(0).getId();
        Long secondId = planRepository.findAll().get(1).getId();
        ResponseEntity<String> response = restTemplate.getForEntity(
                url("/api/plans/compare?ids=" + firstId + "," + secondId), String.class);
        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
    }

    @Test
    void comparePlans_withTooFewIds_returns400() {
        Long firstId = planRepository.findAll().get(0).getId();
        ResponseEntity<String> response = restTemplate.getForEntity(
                url("/api/plans/compare?ids=" + firstId), String.class);
        assertThat(response.getStatusCode().value()).isEqualTo(400);
    }

    @Test
    void metadataEndpoints_returnEnumValues() {
        ResponseEntity<String> cantons = restTemplate.getForEntity(url("/api/metadata/cantons"), String.class);
        assertThat(cantons.getBody()).contains("GE").contains("VD").contains("ZH").contains("BE");

        ResponseEntity<String> types = restTemplate.getForEntity(url("/api/metadata/plan-types"), String.class);
        assertThat(types.getBody()).contains("BASIC").contains("SUPPLEMENTARY");
    }
}
