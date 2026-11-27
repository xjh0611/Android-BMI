package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public final class SimpleItemAdapter extends RecyclerView.Adapter<SimpleItemAdapter.ItemViewHolder> {
    public interface Listener {
        void onClick(SimpleItem item, int position);
        void onLongClick(SimpleItem item, int position);
    }
    private final List<SimpleItem> items = new ArrayList<>();
    private final Listener listener;
    public SimpleItemAdapter(Listener listener) { this.listener = listener; }

    /** Call on the UI thread. This small teaching list does not require a DiffUtil dependency. */
    public void submitItems(List<SimpleItem> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }
    @NonNull @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.row_simple_item, parent, false);
        return new ItemViewHolder(view);
    }
    @Override public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        SimpleItem item = items.get(position);
        holder.title.setText(item.title);
        holder.subtitle.setText(item.subtitle);
        holder.itemView.setOnClickListener(view -> {
            int current = holder.getBindingAdapterPosition();
            if (listener != null && current != RecyclerView.NO_POSITION
                    && current >= 0 && current < items.size()) {
                // Read the current row; do not reuse a stale onBind position/item.
                listener.onClick(items.get(current), current);
            }
        });
        holder.itemView.setOnLongClickListener(view -> {
            int current = holder.getBindingAdapterPosition();
            if (listener == null || current == RecyclerView.NO_POSITION
                    || current < 0 || current >= items.size()) return false;
            listener.onLongClick(items.get(current), current);
            return true;
        });
    }
    @Override public int getItemCount() { return items.size(); }

    static final class ItemViewHolder extends RecyclerView.ViewHolder {
        final TextView title;
        final TextView subtitle;
        ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.componentRowTitle);
            subtitle = itemView.findViewById(R.id.componentRowSubtitle);
        }
    }
}
