package com.example.btnhom_13_03.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.btnhom_13_03.view.AddEditRoomActivity;
import com.example.btnhom_13_03.view.BookingActivity;
import com.example.btnhom_13_03.view.BookingDetailActivity;
import com.example.btnhom_13_03.R;
import com.example.btnhom_13_03.controller.BookingController;
import com.example.btnhom_13_03.controller.CustomerController;
import com.example.btnhom_13_03.model.BookingModel;
import com.example.btnhom_13_03.model.CustomerModel;
import com.example.btnhom_13_03.model.RoomModel;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    private final Context context;
    private final ArrayList<RoomModel> roomList;
    private final BookingController bookingController;
    private final CustomerController customerController;
    private final OnRoomChangedListener listener;

    public interface OnRoomChangedListener {
        void onDataChanged();
    }

    public RoomAdapter(Context context, ArrayList<RoomModel> roomList, OnRoomChangedListener listener) {
        this.context = context;
        this.roomList = roomList;
        this.listener = listener;
        this.bookingController = new BookingController();
        this.customerController = new CustomerController();
    }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_room, parent, false);
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        RoomModel room = roomList.get(position);

        holder.txtRoomName.setText(room.getRoomName());
        holder.txtRoomId.setText("Mã phòng: " + room.getRoomId());

        DecimalFormat df = new DecimalFormat("#,###");
        holder.txtPrice.setText("Giá: " + df.format(room.getPrice()) + " VNĐ");
        holder.txtType.setText("Loại: " + room.getType());

        boolean isBooked = bookingController.isRoomBooked(room.getRoomId());
        if (isBooked) {
            holder.txtStatus.setText("Đã đặt");
            holder.txtStatus.setTextColor(Color.parseColor("#D32F2F"));

            BookingModel booking = bookingController.getCurrentBookingByRoomId(room.getRoomId());
            if (booking != null) {
                CustomerModel customer = customerController.findCustomerById(booking.getCustomerId());
                if (customer != null) {
                    holder.txtCustomer.setVisibility(View.VISIBLE);
                    holder.txtCustomer.setText("Khách: " + customer.getFullName());
                } else {
                    holder.txtCustomer.setVisibility(View.VISIBLE);
                    holder.txtCustomer.setText("Khách: Không xác định");
                }
            }
        } else {
            holder.txtStatus.setText("Trống");
            holder.txtStatus.setTextColor(Color.parseColor("#2E7D32"));
            holder.txtCustomer.setVisibility(View.VISIBLE);
            holder.txtCustomer.setText("Khách: Chưa có");
        }

        holder.itemView.setOnClickListener(v -> {
            if (bookingController.isRoomBooked(room.getRoomId())) {
                Intent intent = new Intent(context, BookingDetailActivity.class);
                intent.putExtra("roomId", room.getRoomId());
                context.startActivity(intent);
            } else {
                Intent intent = new Intent(context, BookingActivity.class);
                intent.putExtra("roomId", room.getRoomId());
                context.startActivity(intent);
            }
        });

        holder.btnMore.setOnClickListener(v -> {
            PopupMenu popupMenu = new PopupMenu(context, holder.btnMore);
            popupMenu.getMenu().add("Sửa phòng");
            popupMenu.getMenu().add("Xóa phòng");
            popupMenu.getMenu().add("Đặt phòng / Xem đặt phòng");

            popupMenu.setOnMenuItemClickListener(item -> {
                String title = item.getTitle().toString();

                if (title.equals("Sửa phòng")) {
                    Intent intent = new Intent(context, AddEditRoomActivity.class);
                    intent.putExtra("mode", "edit");
                    intent.putExtra("position", position);
                    intent.putExtra("room", room);
                    context.startActivity(intent);
                } else if (title.equals("Xóa phòng")) {
                    new AlertDialog.Builder(context)
                            .setTitle("Xác nhận")
                            .setMessage("Bạn có chắc muốn xóa phòng này không?")
                            .setPositiveButton("Có", (dialog, which) -> {
                                roomList.remove(position);
                                notifyDataSetChanged();
                                listener.onDataChanged();
                            })
                            .setNegativeButton("Không", null)
                            .show();
                } else {
                    if (bookingController.isRoomBooked(room.getRoomId())) {
                        Intent intent = new Intent(context, BookingDetailActivity.class);
                        intent.putExtra("roomId", room.getRoomId());
                        context.startActivity(intent);
                    } else {
                        Intent intent = new Intent(context, BookingActivity.class);
                        intent.putExtra("roomId", room.getRoomId());
                        context.startActivity(intent);
                    }
                }
                return true;
            });
            popupMenu.show();
        });
    }

    @Override
    public int getItemCount() {
        return roomList.size();
    }

    public static class RoomViewHolder extends RecyclerView.ViewHolder {
        android.widget.TextView txtRoomName, txtRoomId, txtPrice, txtType, txtStatus, txtCustomer;
        android.widget.ImageView btnMore;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            txtRoomName = itemView.findViewById(R.id.txtRoomName);
            txtRoomId = itemView.findViewById(R.id.txtRoomId);
            txtPrice = itemView.findViewById(R.id.txtPrice);
            txtType = itemView.findViewById(R.id.txtType);
            txtStatus = itemView.findViewById(R.id.txtStatus);
            txtCustomer = itemView.findViewById(R.id.txtCustomer);
            btnMore = itemView.findViewById(R.id.btnMore);
        }
    }
}