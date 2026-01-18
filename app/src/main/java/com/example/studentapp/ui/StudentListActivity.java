package com.example.studentapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import com.example.studentapp.R;
import com.example.studentapp.entities.Student;
import com.example.studentapp.viewmodel.StudentViewModel;
import java.util.ArrayList;
import java.util.List;

public class StudentListActivity extends AppCompatActivity {
    private StudentViewModel viewModel;
    private ListView listView;
    private StudentAdapter adapter;
    private EditText editSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        // Инициализация
        listView = findViewById(R.id.listViewStudents);
        editSearch = findViewById(R.id.editSearch);
        Button btnAdd = findViewById(R.id.buttonAddStudent);
        viewModel = new ViewModelProvider(this).get(StudentViewModel.class);

        // Создаем адаптер с пустым списком
        List<Student> initialList = new ArrayList<>();
        adapter = new StudentAdapter(this, initialList, viewModel);
        listView.setAdapter(adapter);

        // Настройка поиска
        editSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString());
            }

            @Override public void afterTextChanged(Editable s) {}
        });

        // Кнопка добавления
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(StudentListActivity.this, EditStudentActivity.class);
            startActivity(intent);
        });

        // Загрузка данных
        viewModel.getAllStudents().observe(this, students -> {
            if (students != null) {
                adapter.updateData(students);
            }
        });
    }
}