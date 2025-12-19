package com.info.customer.pojo;

import com.info.customer.entity.Address;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToOne;

public class CustomerPojo {


    private int id;

    private String name;

    private String mobile;

    private String gender;

    private Address address;


    public CustomerPojo() {
    }

    public CustomerPojo(String name, String mobile, String gender, Address address) {
        this.name = name;
        this.mobile = mobile;
        this.gender = gender;
        this.address = address;
    }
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

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
