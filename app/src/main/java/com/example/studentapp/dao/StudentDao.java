package com.example.studentapp.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.studentapp.entities.Student;

import java.util.List;

@Dao
public interface StudentDao {
    @Query("SELECT * FROM students ORDER BY lastName")
    LiveData<List<Student>> getAll();

    @Insert
    void insert(Student student);

    @Update
    void update(Student student);

    @Delete
    void delete(Student student);

    @Query("SELECT * FROM students WHERE lastName LIKE :search || '%'")
    LiveData<List<Student>> searchByLastName(String search);

    @Query("SELECT * FROM students WHERE groupId = :groupId")
    LiveData<List<Student>> getStudentByGroup(long groupId);

    @Query("SELECT students.* FROM students " +
            "INNER JOIN university_groups ON students.groupId = university_groups.id " +
            "WHERE students.lastName LIKE :query || '%' " +
            "OR university_groups.number LIKE :query || '%' " +
            "ORDER BY students.lastName")
    LiveData<List<Student>> searchStudents(String query);

    @Query("SELECT * FROM students WHERE id = :studentId LIMIT 1")
    Student getStudentById(long studentId);

}
