package org.acme;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.acme.client.InventoryClient;
import org.acme.client.PaymentClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Path("/shop")
public class OrderResource {

    @Inject
    @RestClient
    InventoryClient inventoryClient;

    @Inject
    @RestClient
    PaymentClient paymentClient;

    @GET
    @Path("/buy")
    public String buy(@QueryParam("name") String name, @QueryParam("count") int count) {

        // Крок 1: Запит на склад
        var flower = inventoryClient.getFlower(name);

        if (flower == null) return "Такої квітки немає.";
        if (flower.quantity < count) return "На складі мало квітів.";

        // Крок 2: Оплата
        double total = flower.price * count;
        String payStatus = paymentClient.pay(total);

        if ("SUCCESS".equals(payStatus)) {
            return "Успішно куплено " + count + " " + name + " за " + total + " грн.";
        } else {
            return "Помилка оплати.";
        }
    }
}