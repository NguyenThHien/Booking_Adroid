package com.example.btnhom_13_03.controller;

import com.example.btnhom_13_03.model.BookingModel;

import java.util.ArrayList;

public class BookingController {

    public ArrayList<BookingModel> getAllBookings() {
        return Data.bookingList;
    }

    public void addBooking(BookingModel booking) {
        Data.bookingList.add(booking);
    }

    public String generateBookingId() {
        return "BK" + String.format("%03d", Data.bookingList.size() + 1);
    }

    public boolean isRoomBooked(String roomId) {
        for (BookingModel booking : Data.bookingList) {
            if (booking.getRoomId().equals(roomId) && booking.getStatus().equals("Đang đặt")) {
                return true;
            }
        }
        return false;
    }

    public BookingModel getCurrentBookingByRoomId(String roomId) {
        for (BookingModel booking : Data.bookingList) {
            if (booking.getRoomId().equals(roomId) && booking.getStatus().equals("Đang đặt")) {
                return booking;
            }
        }
        return null;
    }

    public void cancelBooking(String bookingId) {
        for (BookingModel booking : Data.bookingList) {
            if (booking.getBookingId().equals(bookingId)) {
                booking.setStatus("Đã hủy");
                break;
            }
        }
    }

    public void checkoutBooking(String bookingId) {
        for (BookingModel booking : Data.bookingList) {
            if (booking.getBookingId().equals(bookingId)) {
                booking.setStatus("Đã trả");
                break;
            }
        }
    }
}