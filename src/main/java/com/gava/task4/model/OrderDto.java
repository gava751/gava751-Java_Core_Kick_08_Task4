package com.gava.task4.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class OrderDto {
    private Long orderId;
    private String productName;
    private BigDecimal price;
    private Timestamp orderDate;

    public OrderDto(Long orderId, String productName, BigDecimal price, Timestamp orderDate) {
        this.orderId = orderId;
        this.productName = productName;
        this.price = price;
        this.orderDate = orderDate;
    }

    public Long getOrderId() { return orderId; }
    public String getProductName() { return productName; }
    public BigDecimal getPrice() { return price; }
    public Timestamp getOrderDate() { return orderDate; }
}