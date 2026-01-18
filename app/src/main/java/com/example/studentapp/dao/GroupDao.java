package com.example.studentapp.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.example.studentapp.entities.Group;
import com.example.studentapp.entities.Student;
import java.util.List;


@Dao
public interface GroupDao {
    @Query("SELECT * FROM university_groups ORDER BY number")
    LiveData<List<Group>> getAll();

    @Insert
    void insert(Group group);

    @Update
    void update(Group group);

    @Delete
    void delete(Group group);

    @Query("SELECT COUNT(*) FROM students WHERE groupId =:groupId")
    int getStudentCountInGroup(long groupId);
}
