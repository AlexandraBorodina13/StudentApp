package com.example.studentapp.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.studentapp.entities.Group;
import com.example.studentapp.entities.Student;
import com.example.studentapp.repository.StudentRepository;
import java.util.List;

public class StudentViewModel extends AndroidViewModel{
    private StudentRepository repository;
    private LiveData<List<Group>> allGroups;
    private LiveData<List<Student>> allStudents;

    public StudentViewModel(Application application){
        super(application);
        repository = new StudentRepository(application);
        allGroups = repository.getAllGroups();
        allStudents = repository.getAllStudents();
    }

    public LiveData<List<Group>> getAllGroups(){
        return allGroups;
    }
    public void insertGroup(Group group){
        repository.insertGroup(group);
    }
    public void updateGroup(Group group){
        repository.updateGroup(group);
    }
    public void deleteGroup(Group group){
        repository.deleteGroup(group);
    }


    public LiveData<List<Student>> getAllStudents(){
        return allStudents;
    }
    public void insertStudent(Student student){
        repository.insertStudent(student);
    }
    public void updateStudent (Student student){
        repository.updateStudent(student);
    }
    public void deleteStudent(Student student){
        repository.deleteStudent(student);
    }


    public LiveData<List<Student>> searchStudentByLastName(String lastName){
        return repository.searchStudentByLastName(lastName);
    }

    public LiveData<List<Student>> getStudentByGroup(long groupId){
        return repository.getStudentByGroup(groupId);
    }

    public LiveData<List<Student>> searchStudents(String query) {
        return repository.searchStudents(query);
    }
}
