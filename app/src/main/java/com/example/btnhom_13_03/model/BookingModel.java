package com.example.btnhom_13_03.model;

import java.io.Serializable;

public class BookingModel implements Serializable {
    private String bookingId;
    private String roomId;
    private String customerId;
    private String bookingDate;
    private String checkInDate;
    private String checkOutDate;
    private String status;

    public BookingModel() {
    }

    public BookingModel(String bookingId, String roomId, String customerId,
                        String bookingDate, String checkInDate,
                        String checkOutDate, String status) {
        this.bookingId = bookingId;
        this.roomId = roomId;
        this.customerId = customerId;
        this.bookingDate = bookingDate;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.status = status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}