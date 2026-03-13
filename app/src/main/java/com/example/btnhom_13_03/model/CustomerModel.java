package com.example.btnhom_13_03.model;

import java.io.Serializable;

public class CustomerModel implements Serializable {
    private String customerId;
    private String fullName;
    private String phone;
    private String cccd;

    public CustomerModel() {
    }

    public CustomerModel(String customerId, String fullName, String phone, String cccd) {
        this.customerId = customerId;
        this.fullName = fullName;
        this.phone = phone;
        this.cccd = cccd;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCccd() {
        return cccd;
    }

    public void setCccd(String cccd) {
        this.cccd = cccd;
    }
}