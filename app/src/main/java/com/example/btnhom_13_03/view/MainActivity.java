package com.example.btnhom_13_03.view;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.btnhom_13_03.R;
import com.example.btnhom_13_03.adapter.RoomAdapter;
import com.example.btnhom_13_03.controller.RoomController;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewRooms;
    private FloatingActionButton fabAddRoom;
    private RoomController roomController;
    private RoomAdapter roomAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewRooms = findViewById(R.id.recyclerViewRooms);
        fabAddRoom = findViewById(R.id.fabAddRoom);

        roomController = new RoomController();

        recyclerViewRooms.setLayoutManager(new LinearLayoutManager(this));
        roomAdapter = new RoomAdapter(this, roomController.getAllRooms(), this::refreshList);
        recyclerViewRooms.setAdapter(roomAdapter);

        fabAddRoom.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditRoomActivity.class);
            intent.putExtra("mode", "add");
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshList();
    }

    private void refreshList() {
        roomAdapter.notifyDataSetChanged();
    }
}