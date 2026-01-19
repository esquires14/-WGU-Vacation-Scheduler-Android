package com.example.vacationscheduler.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "vacations")
public class Vacation {
    @PrimaryKey(autoGenerate = true)
    private int vacationID;
    private String title;
    private String hotel;
    private String startDate;
    private String endDate;

    public Vacation(String title, String hotel, String startDate, String endDate) {
        this.title = title;
        this.hotel = hotel;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters
    public int getVacationID() {
        return vacationID;
    }

    public String getTitle() {
        return title;
    }

    public String getHotel() {
        return hotel;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    // Setters
    public void setVacationID(int vacationID) {
        this.vacationID = vacationID;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setHotel(String hotel) {
        this.hotel = hotel;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}