package com.example.studentapp.entities;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "students",
        foreignKeys = @ForeignKey(
                entity = Group.class,
                parentColumns = "id",
                childColumns = "groupId",
                onDelete = ForeignKey.RESTRICT
        ),
        indices = {@Index("groupId")}
)

public class Student {
    @PrimaryKey(autoGenerate = true)
    public  long id;

    public String firstName;
    public String lastName;
    public  String middleName;
    public String birthDate;
    public long groupId;

    public Student(String firstName, String lastName, String middleName, String birthDate, long groupId){
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.birthDate = birthDate;
        this.groupId = groupId;
    }
}
