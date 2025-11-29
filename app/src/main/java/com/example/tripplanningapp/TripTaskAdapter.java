package com.example.tripplanningapp;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TripTaskAdapter extends RecyclerView.Adapter<TripTaskAdapter.TaskViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(TripTask task);
        void onItemLongClick(TripTask task, int position);
    }

    private List<TripTask> tasks;
    private OnItemClickListener listener;

    public TripTaskAdapter(List<TripTask> tasks, OnItemClickListener listener) {
        this.tasks = tasks;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_trip_task, parent, false);
        return new TaskViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        TripTask task = tasks.get(position);
        holder.bind(task, listener, position);
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    public void updateList(List<TripTask> newList) {
        this.tasks = newList;
        notifyDataSetChanged();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {

        ImageView imgCategory;
        TextView tvActivityName;
        TextView tvLocationAndDate;
        TextView tvStatus;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCategory = itemView.findViewById(R.id.imgCategory);
            tvActivityName = itemView.findViewById(R.id.tvActivityName);
            tvLocationAndDate = itemView.findViewById(R.id.tvLocationAndDate);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }

        public void bind(final TripTask task,
                         final OnItemClickListener listener,
                         final int position) {

            tvActivityName.setText(task.getActivityName());
            tvLocationAndDate.setText(task.getLocation() + " • " + task.getDate());

            if (task.isCompleted()) {
                tvStatus.setText("DONE");
                tvStatus.setTextColor(Color.parseColor("#2E7D32")); // أخضر غامق
            } else {
                tvStatus.setText("TODO");
                tvStatus.setTextColor(Color.parseColor("#C62828")); // أحمر
            }

            String cat = task.getCategory();
            int resId;
            if ("Food".equals(cat)) {
                resId = R.drawable.food;
            } else if ("Shopping".equals(cat)) {
                resId = R.drawable.shopping;
            } else if ("Nature".equals(cat)) {
                resId = R.drawable.nature;
            } else {
                resId = R.drawable.culture;
            }
            imgCategory.setImageResource(resId);

            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onItemClick(task);
            });

            itemView.setOnLongClickListener(v -> {
                if (listener != null) listener.onItemLongClick(task, position);
                return true;
            });
        }
    }
}
