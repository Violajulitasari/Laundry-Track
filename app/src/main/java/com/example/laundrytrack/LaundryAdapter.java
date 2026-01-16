package com.example.laundrytrack;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class LaundryAdapter extends RecyclerView.Adapter<LaundryAdapter.ViewHolder> {
    private List<LaundryOrder> list;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onDeleteClick(int id);
    }

    public LaundryAdapter(List<LaundryOrder> list, OnItemClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_laundry, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LaundryOrder item = list.get(position);
        holder.nama.setText(item.getNamaPelanggan());
        holder.detail.setText(item.getBerat() + " kg | Rp" + item.getHarga());
        holder.btnHapus.setOnClickListener(v -> listener.onDeleteClick(item.getId()));
    }

    @Override
    public int getItemCount() { return list.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nama, detail;
        ImageButton btnHapus;
        public ViewHolder(View v) {
            super(v);
            nama = v.findViewById(R.id.txtNama);
            detail = v.findViewById(R.id.txtDetail);
            btnHapus = v.findViewById(R.id.btnHapus);
        }
    }
}