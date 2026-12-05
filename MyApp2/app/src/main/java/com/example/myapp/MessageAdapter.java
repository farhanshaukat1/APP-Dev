package com.example.myapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.List;

// Custom adapter: shows each Message as a row in the ListView
public class MessageAdapter extends ArrayAdapter<Message> {

    public interface OnMoreClick {
        void onClick(View anchor, Message message);
    }

    private final OnMoreClick listener;

    public MessageAdapter(Context ctx, List<Message> data, OnMoreClick listener) {
        super(ctx, 0, data);
        this.listener = listener;
    }

    @NonNull
    @Override
    public View getView(int position, View row, @NonNull ViewGroup parent) {
        if (row == null) {
            row = LayoutInflater.from(getContext()).inflate(R.layout.item_message, parent, false);
        }
        Message m = getItem(position);
        String initial = m.sender.isEmpty() ? "?" : m.sender.substring(0, 1).toUpperCase();

        ((TextView) row.findViewById(R.id.tvInitial)).setText(initial);
        ((TextView) row.findViewById(R.id.tvSender)).setText(m.sender);
        ((TextView) row.findViewById(R.id.tvBody)).setText(m.body);
        row.findViewById(R.id.imgStar).setVisibility(m.starred ? View.VISIBLE : View.GONE);
        row.findViewById(R.id.btnMore).setOnClickListener(v -> listener.onClick(v, m));
        return row;
    }
}
