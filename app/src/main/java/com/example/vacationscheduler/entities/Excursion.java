package com.example.vacationscheduler.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;

@Entity(tableName = "excursions",
        foreignKeys = @ForeignKey(entity = Vacation.class,
                parentColumns = "vacationID",
                childColumns = "vacationID",
                onDelete = ForeignKey.RESTRICT))
public class Excursion {
    @PrimaryKey(autoGenerate = true)
    private int excursionID;
    private String title;
    private String date;
    private int vacationID;

    public Excursion(String title, String date, int vacationID) {
        this.title = title;
        this.date = date;
        this.vacationID = vacationID;
    }

    // Getters and Setters
    public int getExcursionID() { return excursionID; }
    public void setExcursionID(int excursionID) { this.excursionID = excursionID; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public int getVacationID() { return vacationID; }
    public void setVacationID(int vacationID) { this.vacationID = vacationID; }
}