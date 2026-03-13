package com.example.btnhom_13_03.controller;

import com.example.btnhom_13_03.model.CustomerModel;

import java.util.ArrayList;

public class CustomerController {

    public ArrayList<CustomerModel> getAllCustomers() {
        return Data.customerList;
    }

    public CustomerModel findCustomerByPhone(String phone) {
        for (CustomerModel customer : Data.customerList) {
            if (customer.getPhone().equals(phone)) {
                return customer;
            }
        }
        return null;
    }

    public CustomerModel findCustomerById(String customerId) {
        for (CustomerModel customer : Data.customerList) {
            if (customer.getCustomerId().equals(customerId)) {
                return customer;
            }
        }
        return null;
    }

    public void addCustomer(CustomerModel customer) {
        Data.customerList.add(customer);
    }

    public String generateCustomerId() {
        return "KH" + String.format("%03d", Data.customerList.size() + 1);
    }
}