package org.demo.servce;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api")
public class GreetingResource {

    @Path("/hello")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response hello() {
        var message_response = new HelloResponse("Hello from Quarkus REST");
        return Response.ok(message_response).build();
    }
}
