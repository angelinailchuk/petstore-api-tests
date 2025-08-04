package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import models.OrderModel;
import org.testng.annotations.Test;
import utils.OrderFactory;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static specs.RestAssuredSpecs.*;

public class StoreTests extends BaseTest {
    OrderModel order = OrderFactory.defaultOrder();
    private static final int NON_EXISTENT_ORDER_ID = 999_999_999;

    @Test
    @Description("Check pet inventories by status")
    public void getInventoryTest() {
        var response = storeClient.getInventory();

        response.then()
                .spec(ok())
                .body(matchesJsonSchemaInClasspath("schemas/inventory-schema.json"));
    }

    @Test
    @Description("Place an order for a pet with valid data")
    public void createOrderTest() {
        trackCreatedOrder(order);

        var response = storeClient.createOrder(order);

        response.then().spec(ok());
        assertThat(response.jsonPath().getInt("id"), equalTo(order.getId()));
        assertThat(response.jsonPath().getString("status"), equalTo("placed"));
    }

    @Test
    @Description("Get purchase order by ID")
    public void getOrderByIdTest() {
        trackCreatedOrder(order);
        storeClient.createOrder(order);

        var response = storeClient.getOrderById(order.getId());

        response.then().spec(ok());
        assertThat(response.jsonPath().getInt("id"), equalTo(order.getId()));
    }

    @Test
    @Description("Get order by non-existent ID")
    public void getOrderByNonexistentIdTest() {
        var response = storeClient.getOrderById(NON_EXISTENT_ORDER_ID);

        response.then()
                .spec(notFound())
                .body("message", equalTo("Order not found"));
    }

    @Test
    @Description("Delete order by ID")
    public void deleteOrderTest() {
        storeClient.createOrder(order);

        var response = storeClient.deleteOrder(order.getId());

        response.then().spec(ok());
        assertThat(response.jsonPath().getString("message"), equalTo(String.valueOf(order.getId())));
    }

    @Test
    @Description("Delete order by non-existent ID")
    public void deleteOrderByNonexistentIdTest() {
        var response = storeClient.deleteOrder(NON_EXISTENT_ORDER_ID);

        response.then()
                .spec(notFound())
                .body("message", equalTo("Order Not Found"));
    }
}
