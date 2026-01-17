package com.example.vacationscheduler.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vacationscheduler.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class VacationListActivity extends AppCompatActivity {

    private VacationViewModel vacationViewModel;
    private VacationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_list);


        RecyclerView recyclerView = findViewById(R.id.vacationRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new VacationAdapter(vacation -> {
            Intent intent = new Intent(VacationListActivity.this, VacationDetailsActivity.class);
            intent.putExtra("VACATION_ID", vacation.getVacationID());
            startActivity(intent);
        });

        recyclerView.setAdapter(adapter);


        vacationViewModel = new ViewModelProvider(this).get(VacationViewModel.class);
        vacationViewModel.getAllVacations().observe(this, vacations -> {
            adapter.setVacations(vacations);
        });


        FloatingActionButton fab = findViewById(R.id.fabAddVacation);
        fab.setOnClickListener(view -> {
            Intent intent = new Intent(VacationListActivity.this, VacationDetailsActivity.class);
            startActivity(intent);
        });
    }
}