package com.example.btnhom_13_03.controller;

import com.example.btnhom_13_03.model.BookingModel;
import com.example.btnhom_13_03.model.CustomerModel;
import com.example.btnhom_13_03.model.RoomModel;

import java.util.ArrayList;

public class Data {
    public static ArrayList<RoomModel> roomList = new ArrayList<>();
    public static ArrayList<CustomerModel> customerList = new ArrayList<>();
    public static ArrayList<BookingModel> bookingList = new ArrayList<>();

    static {
        roomList.add(new RoomModel("P101", "Phòng 101", 1500000, "Thường", "Phòng tầng 1"));
        roomList.add(new RoomModel("P102", "Phòng 102", 1800000, "Máy lạnh", "Phòng góc"));
        roomList.add(new RoomModel("P103", "Phòng 103", 2000000, "VIP", "Ban công"));

        customerList.add(new CustomerModel("KH001", "Nguyễn Văn An", "0901234567", "001234567890"));
        customerList.add(new CustomerModel("KH002", "Trần Thị Bình", "0912345678", "002345678901"));

        bookingList.add(new BookingModel(
                "BK001",
                "P102",


                "KH001",
                "2026-03-13",
                "2026-03-14",
                "2026-03-20",
                "Đang đặt"
        ));
    }
}