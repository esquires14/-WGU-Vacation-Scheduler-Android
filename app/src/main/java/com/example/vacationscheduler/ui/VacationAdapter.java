package com.example.vacationscheduler.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vacationscheduler.R;
import com.example.vacationscheduler.entities.Vacation;
import java.util.ArrayList;
import java.util.List;

public class VacationAdapter extends RecyclerView.Adapter<VacationAdapter.VacationViewHolder> {

    private List<Vacation> vacations = new ArrayList<>();
    private OnVacationClickListener listener;

    public interface OnVacationClickListener {
        void onVacationClick(Vacation vacation);
    }

    public VacationAdapter(OnVacationClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public VacationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_vacation, parent, false);
        return new VacationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VacationViewHolder holder, int position) {
        Vacation current = vacations.get(position);
        holder.title.setText(current.getTitle());
        holder.dates.setText(current.getStartDate() + " - " + current.getEndDate());
        holder.hotel.setText(current.getHotel());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onVacationClick(current);
            }
        });
    }

    @Override
    public int getItemCount() {
        return vacations.size();
    }

    public void setVacations(List<Vacation> vacations) {
        this.vacations = vacations;
        notifyDataSetChanged();
    }

    static class VacationViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextView dates;
        TextView hotel;

        VacationViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.textVacationTitle);
            dates = itemView.findViewById(R.id.textVacationDates);
            hotel = itemView.findViewById(R.id.textVacationHotel);
        }
    }
}