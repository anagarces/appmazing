package com.campusdual.appmazing.model.dto;

public class DistributorDTO {

    private int id;

    private String name;

   private String product_type;

   private String location;

   private String transport_cost;

   private double min_sale_quantity;

   private int delivery_time;

   private int max_distribution_capacity;

   private String distribution_regions;

   private String product_origin;

   private String email;

   private String phone_number;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProduct_type() {
        return product_type;
    }

    public void setProduct_type(String product_type) {
        this.product_type = product_type;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getTransport_cost() {
        return transport_cost;
    }

    public void setTransport_cost(String transport_cost) {
        this.transport_cost = transport_cost;
    }

    public double getMin_sale_quantity() {
        return min_sale_quantity;
    }

    public void setMin_sale_quantity(double min_sale_quantity) {
        this.min_sale_quantity = min_sale_quantity;
    }

    public int getDelivery_time() {
        return delivery_time;
    }

    public void setDelivery_time(int delivery_time) {
        this.delivery_time = delivery_time;
    }

    public int getMax_distribution_capacity() {
        return max_distribution_capacity;
    }

    public void setMax_distribution_capacity(int max_distribution_capacity) {
        this.max_distribution_capacity = max_distribution_capacity;
    }

    public String getDistribution_regions() {
        return distribution_regions;
    }

    public void setDistribution_regions(String distribution_regions) {
        this.distribution_regions = distribution_regions;
    }

    public String getProduct_origin() {
        return product_origin;
    }

    public void setProduct_origin(String product_origin) {
        this.product_origin = product_origin;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }
}
