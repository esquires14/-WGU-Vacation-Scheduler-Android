package com.example.vacationscheduler.ui;

import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.vacationscheduler.R;
import com.example.vacationscheduler.dao.VacationDAO;
import com.example.vacationscheduler.dao.ExcursionDAO;
import com.example.vacationscheduler.database.VacationDatabase;
import com.example.vacationscheduler.entities.Excursion;
import com.example.vacationscheduler.entities.Vacation;
import com.google.android.material.textfield.TextInputEditText;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExcursionDetailsActivity extends AppCompatActivity {

    private TextInputEditText editTitle, editDate;
    private Button btnSave, btnDelete, btnSetAlert;
    private VacationViewModel viewModel;
    private int excursionID = -1;
    private int vacationID;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
    private Vacation currentVacation;
    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excursion_details);

        // Initialize views
        editTitle = findViewById(R.id.editExcursionTitle);
        editDate = findViewById(R.id.editExcursionDate);
        btnSave = findViewById(R.id.btnSaveExcursion);
        btnDelete = findViewById(R.id.btnDeleteExcursion);
        btnSetAlert = findViewById(R.id.btnSetExcursionAlert);


        viewModel = new ViewModelProvider(this).get(VacationViewModel.class);


        vacationID = getIntent().getIntExtra("VACATION_ID", -1);
        excursionID = getIntent().getIntExtra("EXCURSION_ID", -1);

        if (vacationID == -1) {
            Toast.makeText(this, "Error: No vacation selected", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }


        loadVacationData();


        if (excursionID != -1) {
            loadExcursionData();
        }

        editDate.setOnClickListener(v -> showDatePicker());


        btnSave.setOnClickListener(v -> saveExcursion());
        btnDelete.setOnClickListener(v -> deleteExcursion());
        btnSetAlert.setOnClickListener(v -> setExcursionAlert());
    }

    private void loadVacationData() {
        executorService.execute(() -> {
            VacationDatabase db = VacationDatabase.getDatabase(getApplicationContext());
            VacationDAO dao = db.vacationDAO();
            Vacation vacation = dao.getVacationById(vacationID);

            runOnUiThread(() -> {
                currentVacation = vacation;
            });
        });
    }


    private void loadExcursionData() {
        executorService.execute(() -> {
            VacationDatabase db = VacationDatabase.getDatabase(getApplicationContext());
            ExcursionDAO dao = db.excursionDAO();
            Excursion excursion = dao.getExcursionById(excursionID);

            runOnUiThread(() -> {
                if (excursion != null) {
                    editTitle.setText(excursion.getTitle());
                    editDate.setText(excursion.getDate());
                }
            });
        });
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    calendar.set(year, month, dayOfMonth);
                    editDate.setText(dateFormat.format(calendar.getTime()));
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    private void saveExcursion() {
        String title = editTitle.getText().toString().trim();
        String date = editDate.getText().toString().trim();

        // Validate inputs
        if (title.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!isValidDate(date)) {
            Toast.makeText(this, "Invalid date format. Use MM/dd/yyyy", Toast.LENGTH_SHORT).show();
            return;
        }


        if (currentVacation != null && !isDateInVacationRange(date)) {
            Toast.makeText(this, "Excursion date must be between " +
                            currentVacation.getStartDate() + " and " + currentVacation.getEndDate(),
                    Toast.LENGTH_LONG).show();
            return;
        }

        if (excursionID == -1) {
            Excursion excursion = new Excursion(title, date, vacationID);
            viewModel.insert(excursion);
            Toast.makeText(this, "Excursion saved", Toast.LENGTH_SHORT).show();
        } else {
            Excursion excursion = new Excursion(title, date, vacationID);
            excursion.setExcursionID(excursionID);
            viewModel.update(excursion);
            Toast.makeText(this, "Excursion updated", Toast.LENGTH_SHORT).show();
        }
        finish();
    }


    private boolean isValidDate(String date) {
        try {
            dateFormat.setLenient(false);
            dateFormat.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    private boolean isDateInVacationRange(String excursionDate) {
        if (currentVacation == null) return true;

        try {
            Date exDate = dateFormat.parse(excursionDate);
            Date startDate = dateFormat.parse(currentVacation.getStartDate());
            Date endDate = dateFormat.parse(currentVacation.getEndDate());

            return !exDate.before(startDate) && !exDate.after(endDate);
        } catch (ParseException e) {
            return false;
        }
    }


    private void deleteExcursion() {
        if (excursionID == -1) {
            finish();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Delete Excursion")
                .setMessage("Are you sure you want to delete this excursion?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    Excursion excursion = new Excursion("", "", vacationID);
                    excursion.setExcursionID(excursionID);
                    viewModel.delete(excursion);
                    Toast.makeText(this, "Excursion deleted", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void setExcursionAlert() {
        String dateString = editDate.getText().toString();
        String title = editTitle.getText().toString();

        if (dateString.isEmpty()) {
            Toast.makeText(this, "Please set a date first", Toast.LENGTH_SHORT).show();
            return;
        }

        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
            if (!alarmManager.canScheduleExactAlarms()) {
                Intent intent = new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM);
                startActivity(intent);
                Toast.makeText(this, "Please grant permission to schedule alarms", Toast.LENGTH_LONG).show();
                return;
            }
        }

        try {
            Date date = dateFormat.parse(dateString);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(Calendar.HOUR_OF_DAY, 8);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);

            Intent intent = new Intent(this, ExcursionAlertReceiver.class);
            intent.putExtra("TITLE", title);

            int requestCode = excursionID != -1 ? excursionID + 10000 : (int) System.currentTimeMillis();

            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this,
                    requestCode,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            alarmManager.setExact(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
            Toast.makeText(this, "Alert set for excursion: " + title, Toast.LENGTH_SHORT).show();

        } catch (ParseException e) {
            Toast.makeText(this, "Error setting alert due to invalid date format", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdown();
    }
}