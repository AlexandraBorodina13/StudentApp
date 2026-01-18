package com.example.studentapp.repository;

import android.app.Application;
import android.util.Log;

import androidx.lifecycle.LiveData;
import com.example.studentapp.database.AppDatabase;
import com.example.studentapp.dao.GroupDao;
import com.example.studentapp.dao.StudentDao;
import com.example.studentapp.entities.Group;
import com.example.studentapp.entities.Student;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class StudentRepository {
    private GroupDao groupDao;
    private StudentDao studentDao;
    private LiveData<List<Group>> allGroups;
    private LiveData<List<Student>> allStudents;

    private ExecutorService executor = Executors.newSingleThreadExecutor();

    public StudentRepository(Application application){
        AppDatabase database = AppDatabase.getDatabase(application);
        groupDao = database.groupDao();
        studentDao = database.studentDao();
        allGroups = database.groupDao().getAll();
        allStudents = database.studentDao().getAll();
    }

    // Операции с группами
    public LiveData<List<Group>> getAllGroups(){
        return allGroups;
    }

    public void insertGroup(Group group){
        executor.execute(()-> groupDao.insert(group));
    }

    public void updateGroup(Group group){
        executor.execute(()-> groupDao.update(group));
    }

    public void deleteGroup(Group group){
        executor.execute(()->{
            int studentCount = groupDao.getStudentCountInGroup(group.id);
            if (studentCount == 0){
                groupDao.delete(group);
            }
        });
    }


    // Операции со студентами
    public LiveData<List<Student>> getAllStudents(){
        return allStudents;
    }

    public void insertStudent(Student student){
        executor.execute(()-> studentDao.insert(student));
    }

    public void updateStudent(Student student){
        executor.execute(()-> studentDao.update(student));
    }

    public void deleteStudent(Student student){
        executor.execute(()-> studentDao.delete(student));
    }

    // ФИЛЬТРАЦИЯ
    public LiveData<List<Student>> searchStudentByLastName(String lastName){
        return studentDao.searchByLastName(lastName);
    }
    public LiveData<List<Student>> getStudentByGroup(long groupId){
        return studentDao.getStudentByGroup(groupId);
    }
    public LiveData<List<Student>> searchStudent(String query){
        return studentDao.searchByLastName(query);
    }

    public LiveData<List<Student>> searchStudents(String query) {
        return studentDao.searchStudents(query);
    }

}
