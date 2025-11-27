package org.acme.client;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/payment")
@RegisterRestClient(configKey = "payment-api")
public interface PaymentClient {

    @POST
    String pay(@QueryParam("amount") double amount);
}