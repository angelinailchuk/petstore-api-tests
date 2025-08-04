package models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderModel {
    public int id;
    public int petId;
    public int quantity;
    public String shipDate;
    public String status;
    public boolean complete;
}
