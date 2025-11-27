package org.acme;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import java.util.List;

@Path("/inventory")
public class InventoryResource {

    // Фейкова база даних
    private static final List<Flower> FLOWERS = List.of(
            new Flower("Rose", 50.0, 100),
            new Flower("Tulip", 30.0, 50),
            new Flower("Peony", 80.0, 20)
    );

    @GET
    @Path("/{name}")
    public Flower getFlower(@PathParam("name") String name) {
        return FLOWERS.stream()
                .filter(f -> f.name.equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}