package com.example.vacationscheduler.database;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.vacationscheduler.dao.ExcursionDAO;
import com.example.vacationscheduler.dao.VacationDAO;
import com.example.vacationscheduler.entities.Excursion;
import com.example.vacationscheduler.entities.Vacation;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VacationRepository {
    private VacationDAO vacationDAO;
    private ExcursionDAO excursionDAO;
    private LiveData<List<Vacation>> allVacations;
    private static final int NUMBER_OF_THREADS = 4;
    static final ExecutorService databaseExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    public VacationRepository(Application application) {
        VacationDatabase db = VacationDatabase.getDatabase(application);
        vacationDAO = db.vacationDAO();
        excursionDAO = db.excursionDAO();
        allVacations = vacationDAO.getAllVacations();
    }

    public LiveData<List<Vacation>> getAllVacations() {
        return allVacations;
    }

    public LiveData<List<Excursion>> getExcursionsForVacation(int vacationID) {
        return excursionDAO.getExcursionsForVacation(vacationID);
    }

    public void insert(Vacation vacation) {
        databaseExecutor.execute(() -> vacationDAO.insert(vacation));
    }

    public void update(Vacation vacation) {
        databaseExecutor.execute(() -> vacationDAO.update(vacation));
    }

    public void delete(Vacation vacation) {
        databaseExecutor.execute(() -> {
            int count = excursionDAO.getExcursionCountForVacation(vacation.getVacationID());
            if (count == 0) {
                vacationDAO.delete(vacation);
            }
        });
    }

    public boolean canDeleteVacation(int vacationID) {
        return excursionDAO.getExcursionCountForVacation(vacationID) == 0;
    }

    public void insert(Excursion excursion) {
        databaseExecutor.execute(() -> excursionDAO.insert(excursion));
    }

    public void update(Excursion excursion) {
        databaseExecutor.execute(() -> excursionDAO.update(excursion));
    }

    public void delete(Excursion excursion) {
        databaseExecutor.execute(() -> excursionDAO.delete(excursion));
    }
}