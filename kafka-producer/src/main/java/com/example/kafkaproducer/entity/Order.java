package com.example.kafkaproducer.entity;

public class Order {

    private Integer orderId;
    private String productName;
    private Double price;
    private String customerName;

    public Order() {
    }

    public Order(Integer orderId, String productName, Double price, String customerName) {
        this.orderId = orderId;
        this.productName = productName;
        this.price = price;
        this.customerName = customerName;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
}