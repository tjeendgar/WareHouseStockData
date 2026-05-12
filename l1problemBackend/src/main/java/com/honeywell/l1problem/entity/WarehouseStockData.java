package com.honeywell.l1problem.entity;

import org.springframework.stereotype.Component;

@Component
public class WarehouseStockData {
    private String id;
    private String timestamp;
    private String sku;
    private String movementType;
    private int quantity;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getMovementType() {
        return movementType;
    }

    public void setMovementType(String movementType) {
        this.movementType = movementType;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public WarehouseStockData() {
    }

    public WarehouseStockData(String id, String timestamp, String sku, String movementType, int quantity) {
        this.id = id;
        this.timestamp = timestamp;
        this.sku = sku;
        this.movementType = movementType;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "{"+
                "id='" + id + '\'' +
                ", timestamp='" + timestamp + '\'' +
                ", sku='" + sku + '\'' +
                ", movementType='" + movementType + '\'' +
                ", quantity=" + quantity+
                "}";
    }
}
