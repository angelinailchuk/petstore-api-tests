package base;

import clients.StoreClient;
import models.OrderModel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.ArrayList;
import java.util.List;

public class BaseTest {

    protected StoreClient storeClient;
    protected List<Integer> createdOrderIds;

    private static final Logger logger = LogManager.getLogger(BaseTest.class);


    @BeforeMethod
    public void setUp() {
        logger.info("Initializing StoreClient and preparing test state...");
        storeClient = new StoreClient();
        createdOrderIds = new ArrayList<>();
    }

    @AfterMethod
    public void tearDown() {
        logger.info("Cleaning up created test orders...");
        for (Integer id : createdOrderIds) {
            if (id != null) {
                storeClient.deleteOrder(id);
            }
        }
    }

    protected void trackCreatedOrder(OrderModel order) {
        logger.debug("Tracking created order with ID: {}", order.getId());
        if (!createdOrderIds.contains(order.getId())) {
            createdOrderIds.add(order.getId());
        }
    }
}
