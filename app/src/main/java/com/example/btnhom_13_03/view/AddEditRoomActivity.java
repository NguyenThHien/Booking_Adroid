package com.example.btnhom_13_03.view;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btnhom_13_03.R;
import com.example.btnhom_13_03.controller.RoomController;
import com.example.btnhom_13_03.model.RoomModel;

public class AddEditRoomActivity extends AppCompatActivity {

    private EditText edtRoomId, edtRoomName, edtPrice, edtType, edtNote;
    private Button btnSave;

    private RoomController roomController;
    private String mode;
    private int position = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_room);

        edtRoomId = findViewById(R.id.edtRoomId);
        edtRoomName = findViewById(R.id.edtRoomName);
        edtPrice = findViewById(R.id.edtPrice);
        edtType = findViewById(R.id.edtType);
        edtNote = findViewById(R.id.edtNote);
        btnSave = findViewById(R.id.btnSaveRoom);

        roomController = new RoomController();

        mode = getIntent().getStringExtra("mode");
        if (mode == null) mode = "add";

        if (mode.equals("edit")) {
            RoomModel room = (RoomModel) getIntent().getSerializableExtra("room");
            position = getIntent().getIntExtra("position", -1);

            if (room != null) {
                edtRoomId.setText(room.getRoomId());
                edtRoomName.setText(room.getRoomName());
                edtPrice.setText(String.valueOf(room.getPrice()));
                edtType.setText(room.getType());
                edtNote.setText(room.getNote());

                edtRoomId.setEnabled(false);
            }
        }

        btnSave.setOnClickListener(v -> saveRoom());
    }

    private void saveRoom() {
        String roomId = edtRoomId.getText().toString().trim();
        String roomName = edtRoomName.getText().toString().trim();
        String priceStr = edtPrice.getText().toString().trim();
        String type = edtType.getText().toString().trim();
        String note = edtNote.getText().toString().trim();

        if (TextUtils.isEmpty(roomId)) {
            edtRoomId.setError("Nhập mã phòng");
            edtRoomId.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(roomName)) {
            edtRoomName.setError("Nhập tên phòng");
            edtRoomName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(priceStr)) {
            edtPrice.setError("Nhập giá phòng");
            edtPrice.requestFocus();
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr);
        } catch (Exception e) {
            edtPrice.setError("Giá không hợp lệ");
            edtPrice.requestFocus();
            return;
        }

        if (price < 0) {
            edtPrice.setError("Giá phải lớn hơn hoặc bằng 0");
            edtPrice.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(type)) {
            edtType.setError("Nhập loại phòng");
            edtType.requestFocus();
            return;
        }

        RoomModel room = new RoomModel(roomId, roomName, price, type, note);

        if (mode.equals("edit")) {
            roomController.updateRoom(position, room);
            Toast.makeText(this, "Cập nhật phòng thành công", Toast.LENGTH_SHORT).show();
        } else {
            if (roomController.findRoomById(roomId) != null) {
                edtRoomId.setError("Mã phòng đã tồn tại");
                edtRoomId.requestFocus();
                return;
            }
            roomController.addRoom(room);
            Toast.makeText(this, "Thêm phòng thành công", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}