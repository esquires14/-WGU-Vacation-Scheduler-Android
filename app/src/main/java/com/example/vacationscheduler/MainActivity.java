package com.example.vacationscheduler;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.example.vacationscheduler.ui.VacationDetailsActivity;
import com.example.vacationscheduler.ui.VacationListActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnViewVacations).setOnClickListener(v -> {
            startActivity(new Intent(this, VacationListActivity.class));
        });

        findViewById(R.id.btnAddVacations).setOnClickListener(v -> {
            Intent i = new Intent(this, VacationDetailsActivity.class);
            i.putExtra("VACATION_ID", -1);
            startActivity(i);
        });
    }
}
