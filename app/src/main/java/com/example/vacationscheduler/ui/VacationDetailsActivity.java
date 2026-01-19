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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vacationscheduler.R;
import com.example.vacationscheduler.dao.VacationDAO;
import com.example.vacationscheduler.database.VacationDatabase;
import com.example.vacationscheduler.entities.Vacation;
import com.google.android.material.textfield.TextInputEditText;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VacationDetailsActivity extends AppCompatActivity {

    private TextInputEditText editTitle, editHotel, editStartDate, editEndDate;
    private Button btnSave, btnDelete, btnSetStartAlert, btnSetEndAlert, btnShare, btnAddExcursion;
    private RecyclerView excursionRecyclerView;
    private ExcursionAdapter excursionAdapter;
    private VacationViewModel viewModel;
    private int vacationID = -1;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_details);

        // Initialize views
        editTitle = findViewById(R.id.editVacationTitle);
        editHotel = findViewById(R.id.editHotel);
        editStartDate = findViewById(R.id.editStartDate);
        editEndDate = findViewById(R.id.editEndDate);
        btnSave = findViewById(R.id.btnSaveVacation);
        btnDelete = findViewById(R.id.btnDeleteVacation);
        btnSetStartAlert = findViewById(R.id.btnSetStartAlert);
        btnSetEndAlert = findViewById(R.id.btnSetEndAlert);
        btnShare = findViewById(R.id.btnShareVacation);
        btnAddExcursion = findViewById(R.id.btnAddExcursion);
        excursionRecyclerView = findViewById(R.id.excursionRecyclerView);

        // Set up ViewModel
        viewModel = new ViewModelProvider(this).get(VacationViewModel.class);

        // Set up excursion RecyclerView
        excursionRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        excursionAdapter = new ExcursionAdapter(excursion -> {
            Intent intent = new Intent(VacationDetailsActivity.this, ExcursionDetailsActivity.class);
            intent.putExtra("EXCURSION_ID", excursion.getExcursionID());
            intent.putExtra("VACATION_ID", vacationID);
            startActivity(intent);
        });
        excursionRecyclerView.setAdapter(excursionAdapter);

        // Get vacation ID if editing
        vacationID = getIntent().getIntExtra("VACATION_ID", -1);

        // Load vacation data if editing
        if (vacationID != -1) {
            loadVacationData();

            // Load excursions for this vacation
            viewModel.getExcursionsForVacation(vacationID).observe(this, excursions -> {
                excursionAdapter.setExcursions(excursions);
            });
        }

        // Set up date pickers
        editStartDate.setOnClickListener(v -> showDatePicker(editStartDate));
        editEndDate.setOnClickListener(v -> showDatePicker(editEndDate));

        // Set up button listeners
        btnSave.setOnClickListener(v -> saveVacation());
        btnDelete.setOnClickListener(v -> deleteVacation());
        btnSetStartAlert.setOnClickListener(v -> setAlert(editStartDate.getText().toString(), true));
        btnSetEndAlert.setOnClickListener(v -> setAlert(editEndDate.getText().toString(), false));
        btnShare.setOnClickListener(v -> shareVacation());
        btnAddExcursion.setOnClickListener(v -> {
            if (vacationID != -1) {
                Intent intent = new Intent(VacationDetailsActivity.this, ExcursionDetailsActivity.class);
                intent.putExtra("VACATION_ID", vacationID);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Please save vacation first", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadVacationData() {
        executorService.execute(() -> {
            VacationDatabase db = VacationDatabase.getDatabase(getApplicationContext());
            VacationDAO dao = db.vacationDAO();
            Vacation vacation = dao.getVacationById(vacationID);

            runOnUiThread(() -> {
                if (vacation != null) {
                    editTitle.setText(vacation.getTitle());
                    editHotel.setText(vacation.getHotel());
                    editStartDate.setText(vacation.getStartDate());
                    editEndDate.setText(vacation.getEndDate());
                }
            });
        });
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

        // Validate inputs
        if (title.isEmpty() || hotel.isEmpty() || startDate.isEmpty() || endDate.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }


        if (!isValidDate(startDate) || !isValidDate(endDate)) {
            Toast.makeText(this, "Invalid date format. Use MM/dd/yyyy", Toast.LENGTH_SHORT).show();
            return;
        }


        try {
            Date start = dateFormat.parse(startDate);
            Date end = dateFormat.parse(endDate);
            if (end.before(start) || end.equals(start)) {
                Toast.makeText(this, "End date must be after start date", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (ParseException e) {
            Toast.makeText(this, "Error parsing dates", Toast.LENGTH_SHORT).show();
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

    private boolean isValidDate(String date) {
        try {
            dateFormat.setLenient(false);
            dateFormat.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }


    private void deleteVacation() {
        if (vacationID == -1) {
            finish();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Delete Vacation")
                .setMessage("Are you sure you want to delete this vacation?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    viewModel.canDeleteVacation(vacationID, canDelete -> {
                        runOnUiThread(() -> {
                            if (canDelete) {
                                Vacation vacation = new Vacation("", "", "", "");
                                vacation.setVacationID(vacationID);
                                viewModel.delete(vacation);
                                Toast.makeText(this, "Vacation deleted", Toast.LENGTH_SHORT).show();
                                finish();
                            } else {
                                Toast.makeText(this, "Cannot delete vacation with excursions", Toast.LENGTH_LONG).show();
                            }
                        });
                    });
                })
                .setNegativeButton("Cancel", null)
                .show();
    }


    private void setAlert(String dateString, boolean isStart) {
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

            Intent intent = new Intent(this, VacationAlertReceiver.class);
            intent.putExtra("TITLE", editTitle.getText().toString());
            intent.putExtra("IS_START", isStart);

            int requestCode = isStart ? vacationID * 2 : vacationID * 2 + 1;

            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this,
                    requestCode,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            alarmManager.setExact(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
            Toast.makeText(this, "Alert set for " + (isStart ? "start" : "end") + " date", Toast.LENGTH_SHORT).show();
        } catch (ParseException e) {
            Toast.makeText(this, "Error setting alert", Toast.LENGTH_SHORT).show();
        }
    }


    private void shareVacation() {
        String title = editTitle.getText().toString();
        String hotel = editHotel.getText().toString();
        String startDate = editStartDate.getText().toString();
        String endDate = editEndDate.getText().toString();

        String shareText = "Vacation: " + title + "\n" +
                "Hotel: " + hotel + "\n" +
                "Start Date: " + startDate + "\n" +
                "End Date: " + endDate;

        Intent sendIntent = new Intent();
        sendIntent.setAction(Intent.ACTION_SEND);
        sendIntent.putExtra(Intent.EXTRA_TEXT, shareText);
        sendIntent.setType("text/plain");

        Intent shareIntent = Intent.createChooser(sendIntent, "Share Vacation Details");
        startActivity(shareIntent);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdown();
    }
}