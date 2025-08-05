package org.ecp.agenda;

import org.eclipse.microprofile.health.HealthCheck;
import org.eclipse.microprofile.health.HealthCheckResponse;
import org.eclipse.microprofile.health.Readiness;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Readiness
public class ReadnessCheck implements HealthCheck {

    @RestClient
    StarwarsService starwarsService;

    @Override
    public HealthCheckResponse call() {
        if (starwarsService.getStarships().contains(starwarsService.FALLBACK)) {
            return HealthCheckResponse.down("Readiness Check: ERROR");
        } else {
            return HealthCheckResponse.up("Readiness Check: OK");
        }
    }
}
