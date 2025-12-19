package com.info.customer.dto;

import com.info.customer.entity.Address;
import com.info.customer.pojo.AddressDto;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToOne;

public class CustomerDto {
    private int id;

    private String name;

    private String mobile;

    private String gender;

    private AddressDto addressDto;

    public CustomerDto() {
    }

    public CustomerDto(int id, String name, String mobile, String gender, AddressDto addressDto) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
        this.gender = gender;
        this.addressDto = addressDto;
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

    public AddressDto getAddressDto() {
        return addressDto;
    }

    public void setAddressDto(AddressDto addressDto) {
        this.addressDto = addressDto;
    }
}
