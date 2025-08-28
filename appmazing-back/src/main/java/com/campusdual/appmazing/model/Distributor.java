package com.campusdual.appmazing.model;
import javax.persistence.*;

@Entity
@Table(name="DISTRIBUTORS")
public class Distributor {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private int id;

    @Column
    private String name;

    @Column
    private String product_type;

    @Column
    private String location;

    @Column
    private String transport_cost;

    @Column
    private double min_sale_quantity;

    @Column
    private int delivery_time;

    @Column
    private int max_distribution_capacity;

    @Column
    private String distribution_regions;

    @Column
    private String product_origin;

    @Column
    private String transport_type;

    @Column
    private String email;

    @Column
    private String phone_number;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public int getDelivery_time() {
        return delivery_time;
    }

    public void setDelivery_time(int delivery_time) {
        this.delivery_time = delivery_time;
    }

    public double getMin_sale_quantity() {
        return min_sale_quantity;
    }

    public void setMin_sale_quantity(double min_sale_quantity) {
        this.min_sale_quantity = min_sale_quantity;
    }

    public int getMax_distribution_capacity() {
        return max_distribution_capacity;
    }

    public void setMax_distribution_capacity(int max_distribution_capacity) {
        this.max_distribution_capacity = max_distribution_capacity;
    }

    public String getProduct_origin() {
        return product_origin;
    }

    public void setProduct_origin(String product_origin) {
        this.product_origin = product_origin;
    }

    public String getDistribution_regions() {
        return distribution_regions;
    }

    public void setDistribution_regions(String distribution_regions) {
        this.distribution_regions = distribution_regions;
    }

    public String getTransport_type() {
        return transport_type;
    }

    public void setTransport_type(String transport_type) {
        this.transport_type = transport_type;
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
