package com.example.vacationscheduler.ui;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.vacationscheduler.database.VacationRepository;
import com.example.vacationscheduler.entities.Excursion;
import com.example.vacationscheduler.entities.Vacation;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VacationViewModel extends AndroidViewModel {
    private VacationRepository repository;
    private LiveData<List<Vacation>> allVacations;
    private ExecutorService executorService = Executors.newSingleThreadExecutor();

    public VacationViewModel(Application application) {
        super(application);
        repository = new VacationRepository(application);
        allVacations = repository.getAllVacations();
    }

    public LiveData<List<Vacation>> getAllVacations() {
        return allVacations;
    }
    public LiveData<Vacation> getVacationById(int id) {
        return repository.getVacationById(id);
    }

    public void insert(Vacation vacation) {
        repository.insert(vacation);
    }

    public void update(Vacation vacation) {
        repository.update(vacation);
    }

    public void delete(Vacation vacation) {
        repository.delete(vacation);
    }

    public void canDeleteVacation(int vacationID, CanDeleteCallback callback) {
        executorService.execute(() -> {
            boolean canDelete = repository.canDeleteVacation(vacationID);
            callback.onResult(canDelete);
        });
    }

    public LiveData<List<Excursion>> getExcursionsForVacation(int vacationID) {
        return repository.getExcursionsForVacation(vacationID);
    }

    public void insert(Excursion excursion) {
        repository.insert(excursion);
    }

    public void update(Excursion excursion) {
        repository.update(excursion);
    }

    public void delete(Excursion excursion) {
        repository.delete(excursion);
    }

    public interface CanDeleteCallback {
        void onResult(boolean canDelete);
    }
}