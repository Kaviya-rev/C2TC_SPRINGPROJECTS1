// Customer1.java
package com.tnsif.ID;

import org.springframework.stereotype.Component;

@Component   // ✅ Add this so Spring will create a bean
public class Customer1 {
    private int cid;
    private String name;
    private String city;

    public Customer1() {  // default constructor
        System.out.println("Customer1 class object has been created..");
    }

    public void order() {
        System.out.println("Customer1 ordering the product..");
    }

    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}