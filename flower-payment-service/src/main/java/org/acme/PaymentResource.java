package org.acme;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@Path("/payment")
public class PaymentResource {

    @POST
    public String pay(@QueryParam("amount") double amount) {
        System.out.println("Processing payment: " + amount);
        if (amount < 0) return "FAIL";
        return "SUCCESS";
    }
}