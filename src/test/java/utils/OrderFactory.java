package utils;

import models.OrderModel;
import java.time.Instant;
import java.util.concurrent.ThreadLocalRandom;

public class OrderFactory {
    public static OrderModel defaultOrder() {
        return OrderModel.builder()
                .id(ThreadLocalRandom.current().nextInt(1_000_000))
                .petId(0)
                .quantity(0)
                .shipDate(Instant.now().toString())
                .status("placed")
                .complete(true)
                .build();
    }
}