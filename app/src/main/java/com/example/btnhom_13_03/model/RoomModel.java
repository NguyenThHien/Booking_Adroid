package com.example.btnhom_13_03.model;

import java.io.Serializable;

public class RoomModel implements Serializable {
    private String roomId;
    private String roomName;
    private double price;
    private String type;
    private String note;

    public RoomModel() {
    }

    public RoomModel(String roomId, String roomName, double price, String type, String note) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.price = price;
        this.type = type;
        this.note = note;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}