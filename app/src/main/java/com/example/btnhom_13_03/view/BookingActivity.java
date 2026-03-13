package com.example.btnhom_13_03.view;


import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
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

public class BookingActivity extends AppCompatActivity {

    private TextView txtRoomInfo;
    private EditText edtPhone, edtCustomerName, edtCccd, edtBookingDate, edtCheckInDate, edtCheckOutDate;
    private Button btnFindCustomer, btnConfirmBooking;

    private String roomId;
    private RoomController roomController;
    private CustomerController customerController;
    private BookingController bookingController;
    private CustomerModel foundCustomer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        txtRoomInfo = findViewById(R.id.txtRoomInfo);
        edtPhone = findViewById(R.id.edtPhone);
        edtCustomerName = findViewById(R.id.edtCustomerName);
        edtCccd = findViewById(R.id.edtCccd);
        edtBookingDate = findViewById(R.id.edtBookingDate);
        edtCheckInDate = findViewById(R.id.edtCheckInDate);
        edtCheckOutDate = findViewById(R.id.edtCheckOutDate);
        btnFindCustomer = findViewById(R.id.btnFindCustomer);
        btnConfirmBooking = findViewById(R.id.btnConfirmBooking);

        roomController = new RoomController();
        customerController = new CustomerController();
        bookingController = new BookingController();

        roomId = getIntent().getStringExtra("roomId");
        RoomModel room = roomController.findRoomById(roomId);

        if (room != null) {
            txtRoomInfo.setText("Đặt phòng: " + room.getRoomName() + " - " + room.getRoomId());
        }

        btnFindCustomer.setOnClickListener(v -> findCustomerByPhone());
        btnConfirmBooking.setOnClickListener(v -> confirmBooking());
    }

    private void findCustomerByPhone() {
        String phone = edtPhone.getText().toString().trim();

        if (TextUtils.isEmpty(phone)) {
            edtPhone.setError("Nhập số điện thoại");
            edtPhone.requestFocus();
            return;
        }

        foundCustomer = customerController.findCustomerByPhone(phone);

        if (foundCustomer != null) {
            edtCustomerName.setText(foundCustomer.getFullName());
            edtCccd.setText(foundCustomer.getCccd());
            Toast.makeText(this, "Đã tìm thấy khách hàng", Toast.LENGTH_SHORT).show();
        } else {
            edtCustomerName.setText("");
            edtCccd.setText("");
            Toast.makeText(this, "Chưa có khách, hãy nhập mới", Toast.LENGTH_SHORT).show();
        }
    }

    private void confirmBooking() {
        String phone = edtPhone.getText().toString().trim();
        String name = edtCustomerName.getText().toString().trim();
        String cccd = edtCccd.getText().toString().trim();
        String bookingDate = edtBookingDate.getText().toString().trim();
        String checkInDate = edtCheckInDate.getText().toString().trim();
        String checkOutDate = edtCheckOutDate.getText().toString().trim();

        if (TextUtils.isEmpty(phone)) {
            edtPhone.setError("Nhập số điện thoại");
            edtPhone.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(name)) {
            edtCustomerName.setError("Nhập tên khách hàng");
            edtCustomerName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(cccd)) {
            edtCccd.setError("Nhập CCCD");
            edtCccd.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(bookingDate)) {
            edtBookingDate.setError("Nhập ngày đặt");
            edtBookingDate.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(checkInDate)) {
            edtCheckInDate.setError("Nhập ngày vào");
            edtCheckInDate.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(checkOutDate)) {
            edtCheckOutDate.setError("Nhập ngày ra");
            edtCheckOutDate.requestFocus();
            return;
        }

        if (bookingController.isRoomBooked(roomId)) {
            Toast.makeText(this, "Phòng này đang được đặt", Toast.LENGTH_SHORT).show();
            return;
        }

        CustomerModel customer = customerController.findCustomerByPhone(phone);
        if (customer == null) {
            String customerId = customerController.generateCustomerId();
            customer = new CustomerModel(customerId, name, phone, cccd);
            customerController.addCustomer(customer);
        }

        String bookingId = bookingController.generateBookingId();
        BookingModel booking = new BookingModel(
                bookingId,
                roomId,
                customer.getCustomerId(),
                bookingDate,
                checkInDate,
                checkOutDate,
                "Đang đặt"
        );

        bookingController.addBooking(booking);

        Toast.makeText(this, "Đặt phòng thành công", Toast.LENGTH_SHORT).show();
        finish();
    }
}