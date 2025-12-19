package com.info.customer.pojo;

public class AddressDto {
    private int door;
    private String street;
    private String area;
    private int pin;

    public AddressDto(int door, String street, String area, int pin) {
        this.door = door;
        this.street = street;
        this.area = area;
        this.pin = pin;
    }

    public AddressDto() {
    }

    public int getDoor() {
        return door;
    }

    public void setDoor(int door) {
        this.door = door;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }
}

