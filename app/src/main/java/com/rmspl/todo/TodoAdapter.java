package com.rmspl.todo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TodoAdapter extends RecyclerView.Adapter<TodoAdapter.TodoViewHolder> {

    private ArrayList<Todo> todoList;
    private OnTodoClickListener listener;

    public interface OnTodoClickListener {
        void onEditClick(Todo todo);
        void onItemLongClick(Todo todo);
    }

    public TodoAdapter(ArrayList<Todo> todoList, OnTodoClickListener listener) {
        this.todoList = todoList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TodoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_todo, parent, false);
        return new TodoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TodoViewHolder holder, int position) {
        Todo todo = todoList.get(position);
        holder.tvTask.setText(todo.task);
        
        String formattedStart = formatDate(todo.start_time);
        String formattedEnd = formatDate(todo.end_time);
        holder.tvTime.setText(formattedStart + " - " + formattedEnd);

        holder.btnEdit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEditClick(todo);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) {
                listener.onItemLongClick(todo);
            }
            return true;
        });
    }

    private String formatDate(int dateInt) {
        String s = String.valueOf(dateInt);
        // If the date was stored as ddmmyyyy (e.g., 1012023 for 01/01/2023)
        if (s.length() == 7) {
            s = "0" + s;
        }
        if (s.length() == 8) {
            return s.substring(0, 2) + "/" + s.substring(2, 4) + "/" + s.substring(4);
        }
        return s; // Fallback if format is unexpected
    }

    @Override
    public int getItemCount() {
        return todoList.size();
    }

    public void updateData(ArrayList<Todo> newList) {
        this.todoList = newList;
        notifyDataSetChanged();
    }

    static class TodoViewHolder extends RecyclerView.ViewHolder {
        TextView tvTask, tvTime;
        ImageButton btnEdit;

        public TodoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTask = itemView.findViewById(R.id.tvTask);
            tvTime = itemView.findViewById(R.id.tvTime);
            btnEdit = itemView.findViewById(R.id.btnEdit);
        }
    }
}
