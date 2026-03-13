package com.example.btnhom_13_03.controller;

import com.example.btnhom_13_03.controller.Data;
import com.example.btnhom_13_03.model.RoomModel;

import java.util.ArrayList;

public class RoomController {

    public ArrayList<RoomModel> getAllRooms() {
        return Data.roomList;
    }

    public void addRoom(RoomModel room) {
        Data.roomList.add(room);
    }

    public void updateRoom(int position, RoomModel room) {
        if (position >= 0 && position < Data.roomList.size()) {
            Data.roomList.set(position, room);
        }
    }

    public void deleteRoom(int position) {
        if (position >= 0 && position < Data.roomList.size()) {
            Data.roomList.remove(position);
        }
    }

    public RoomModel findRoomById(String roomId) {
        for (RoomModel room : Data.roomList) {
            if (room.getRoomId().equalsIgnoreCase(roomId)) {
                return room;
            }
        }
        return null;
    }
}