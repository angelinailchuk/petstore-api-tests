package clients;

import io.restassured.response.Response;
import models.OrderModel;

import static io.restassured.RestAssured.given;
import static specs.RestAssuredSpecs.getRequestSpec;

public class StoreClient {
    private static final String ORDER_PATH = "/store/order/";
    private static final String INVENTORY_PATH = "/store/inventory/";

    public Response getInventory() {
        return given()
                .spec(getRequestSpec())
                .when()
                .get(INVENTORY_PATH);
    }

    public Response createOrder(OrderModel order) {
        return given()
                .spec(getRequestSpec())
                .body(order)
                .when()
                .post(ORDER_PATH);
    }

    public Response getOrderById(int id) {
        return given()
                .spec(getRequestSpec())
                .when()
                .get(ORDER_PATH + id);
    }

    public Response deleteOrder(int id) {
        return given()
                .spec(getRequestSpec())
                .when()
                .delete(ORDER_PATH + id);
    }
}
