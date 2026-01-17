package com.example.vacationscheduler;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.vacationscheduler.ui.VacationListActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnViewVacations = findViewById(R.id.btnViewVacations);
        btnViewVacations.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, VacationListActivity.class);
            startActivity(intent);
        });
    }
}