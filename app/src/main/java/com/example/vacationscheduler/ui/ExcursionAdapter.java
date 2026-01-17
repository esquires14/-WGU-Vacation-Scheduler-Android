package com.example.vacationscheduler.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vacationscheduler.R;
import com.example.vacationscheduler.entities.Excursion;
import java.util.ArrayList;
import java.util.List;

public class ExcursionAdapter extends RecyclerView.Adapter<ExcursionAdapter.ExcursionViewHolder> {

    private List<Excursion> excursions = new ArrayList<>();
    private OnExcursionClickListener listener;

    public interface OnExcursionClickListener {
        void onExcursionClick(Excursion excursion);
    }

    public ExcursionAdapter(OnExcursionClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ExcursionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_excursion, parent, false);
        return new ExcursionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExcursionViewHolder holder, int position) {
        Excursion current = excursions.get(position);
        holder.title.setText(current.getTitle());
        holder.date.setText(current.getDate());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onExcursionClick(current);
            }
        });
    }

    @Override
    public int getItemCount() {
        return excursions.size();
    }

    public void setExcursions(List<Excursion> excursions) {
        this.excursions = excursions;
        notifyDataSetChanged();
    }

    static class ExcursionViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextView date;

        ExcursionViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.textExcursionTitle);
            date = itemView.findViewById(R.id.textExcursionDate);
        }
    }
}
