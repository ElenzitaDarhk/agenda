package org.ecp.agenda;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Path("/starship")
@Produces(MediaType.APPLICATION_JSON)
public class StarshipResource {

    @RestClient
    StarwarsService starwarsService;

    @GET
    public String get() {
        return starwarsService.getStarships();
    }
}
