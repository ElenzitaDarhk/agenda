package org.ecp.agenda;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/Contato")
@Produces(MediaType.TEXT_PLAIN)
@Consumes(MediaType.TEXT_PLAIN)
public class ContatoResource {

    @GET
    public String get() {
        return "Hello from Quarkus REST - Contato Resource";
    }

    @GET
    @Path("/outro")
    public String getDiferente() {
        return "Hello from diferent endpoint Quarkus REST - Contato Resource";
    }

    @POST
    public String add(String name) {
        return name;
    }

    @PUT
    public String put(String name) {
        return "PUT: " + name;
    }

    @DELETE
    public String delete(String name) {
        return "DELETE: " + name;
    }
}
