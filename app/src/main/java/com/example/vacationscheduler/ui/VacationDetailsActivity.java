package com.example.vacationscheduler.ui;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.vacationscheduler.R;
import com.example.vacationscheduler.entities.Vacation;
import com.google.android.material.textfield.TextInputEditText;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class VacationDetailsActivity extends AppCompatActivity {

    private TextInputEditText editTitle, editHotel, editStartDate, editEndDate;
    private Button btnSave;
    private VacationViewModel viewModel;
    private int vacationID = -1;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.US);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_details);


        editTitle = findViewById(R.id.editVacationTitle);
        editHotel = findViewById(R.id.editHotel);
        editStartDate = findViewById(R.id.editStartDate);
        editEndDate = findViewById(R.id.editEndDate);
        btnSave = findViewById(R.id.btnSaveVacation);


        viewModel = new ViewModelProvider(this).get(VacationViewModel.class);


        vacationID = getIntent().getIntExtra("VACATION_ID", -1);


        editStartDate.setOnClickListener(v -> showDatePicker(editStartDate));
        editEndDate.setOnClickListener(v -> showDatePicker(editEndDate));


        btnSave.setOnClickListener(v -> saveVacation());
    }

    private void showDatePicker(TextInputEditText editText) {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    calendar.set(year, month, dayOfMonth);
                    editText.setText(dateFormat.format(calendar.getTime()));
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    private void saveVacation() {
        String title = editTitle.getText().toString().trim();
        String hotel = editHotel.getText().toString().trim();
        String startDate = editStartDate.getText().toString().trim();
        String endDate = editEndDate.getText().toString().trim();


        if (title.isEmpty() || hotel.isEmpty() || startDate.isEmpty() || endDate.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }


        if (vacationID == -1) {
            Vacation vacation = new Vacation(title, hotel, startDate, endDate);
            viewModel.insert(vacation);
            Toast.makeText(this, "Vacation saved", Toast.LENGTH_SHORT).show();
        } else {
            Vacation vacation = new Vacation(title, hotel, startDate, endDate);
            vacation.setVacationID(vacationID);
            viewModel.update(vacation);
            Toast.makeText(this, "Vacation updated", Toast.LENGTH_SHORT).show();
        }
        finish();
    }
}