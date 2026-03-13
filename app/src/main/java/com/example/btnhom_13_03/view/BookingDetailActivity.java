package com.example.btnhom_13_03.view;


import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btnhom_13_03.R;
import com.example.btnhom_13_03.controller.BookingController;
import com.example.btnhom_13_03.controller.CustomerController;
import com.example.btnhom_13_03.controller.RoomController;
import com.example.btnhom_13_03.model.BookingModel;
import com.example.btnhom_13_03.model.CustomerModel;
import com.example.btnhom_13_03.model.RoomModel;

public class BookingDetailActivity extends AppCompatActivity {

    private TextView txtRoomDetail, txtCustomerDetail, txtBookingDetail;
    private Button btnCheckout, btnCancelBooking;

    private BookingController bookingController;
    private CustomerController customerController;
    private RoomController roomController;

    private BookingModel booking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_detail);

        txtRoomDetail = findViewById(R.id.txtRoomDetail);
        txtCustomerDetail = findViewById(R.id.txtCustomerDetail);
        txtBookingDetail = findViewById(R.id.txtBookingDetail);
        btnCheckout = findViewById(R.id.btnCheckout);
        btnCancelBooking = findViewById(R.id.btnCancelBooking);

        bookingController = new BookingController();
        customerController = new CustomerController();
        roomController = new RoomController();

        String roomId = getIntent().getStringExtra("roomId");

        booking = bookingController.getCurrentBookingByRoomId(roomId);
        RoomModel room = roomController.findRoomById(roomId);

        if (room != null) {
            txtRoomDetail.setText(
                    "Phòng: " + room.getRoomName() +
                            "\nMã phòng: " + room.getRoomId() +
                            "\nGiá: " + room.getPrice() +
                            "\nLoại: " + room.getType()
            );
        }

        if (booking != null) {
            CustomerModel customer = customerController.findCustomerById(booking.getCustomerId());

            if (customer != null) {
                txtCustomerDetail.setText(
                        "Khách hàng:\n" +
                                "Tên: " + customer.getFullName() +
                                "\nSĐT: " + customer.getPhone() +
                                "\nCCCD: " + customer.getCccd()
                );
            }

            txtBookingDetail.setText(
                    "Thông tin đặt phòng:\n" +
                            "Mã đặt: " + booking.getBookingId() +
                            "\nNgày đặt: " + booking.getBookingDate() +
                            "\nNgày vào: " + booking.getCheckInDate() +
                            "\nNgày ra: " + booking.getCheckOutDate() +
                            "\nTrạng thái: " + booking.getStatus()
            );
        }

        btnCheckout.setOnClickListener(v -> {
            if (booking != null) {
                bookingController.checkoutBooking(booking.getBookingId());
                Toast.makeText(this, "Đã trả phòng", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        btnCancelBooking.setOnClickListener(v -> {
            if (booking != null) {
                bookingController.cancelBooking(booking.getBookingId());
                Toast.makeText(this, "Đã hủy đặt phòng", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}