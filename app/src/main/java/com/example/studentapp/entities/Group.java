package com.example.studentapp.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "university_groups")
public class Group {
    @PrimaryKey(autoGenerate = true)
    public long id;

    public String number; // Номер группы
    public String facultyName;

    public Group(String number, String facultyName){
        this.number = number;
        this.facultyName = facultyName;
    }

    @Override
    public String toString() {
        return number + " - " + facultyName;
    }
}
