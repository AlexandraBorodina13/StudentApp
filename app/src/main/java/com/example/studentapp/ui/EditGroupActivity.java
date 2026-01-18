package com.example.studentapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import com.example.studentapp.R;
import com.example.studentapp.entities.Group;
import com.example.studentapp.viewmodel.StudentViewModel;

public class EditGroupActivity extends AppCompatActivity {
    private EditText editNumber, editFaculty;
    private Button btnSave;
    private StudentViewModel viewModel;
    private long groupId = -1; // -1 = новая группа
    private Group currentGroup; // Текущая группа для редактирования

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_group);

        editNumber = findViewById(R.id.editGroupNumber);
        editFaculty = findViewById(R.id.editFacultyName);
        btnSave = findViewById(R.id.buttonSaveGroup);

        // Инициализация ViewModel
        viewModel = new ViewModelProvider(this).get(StudentViewModel.class);

        // Получаем ID группы из Intent (если редактирование)
        if (getIntent().hasExtra("GROUP_ID")) {
            groupId = getIntent().getLongExtra("GROUP_ID", -1);
            if (groupId != -1) {
                loadGroupData(groupId);
            }
        }

        btnSave.setOnClickListener(v -> saveGroup());
    }

    private void loadGroupData(long groupId) {
        // Загружаем все группы и находим нужную
        viewModel.getAllGroups().observe(this, groups -> {
            if (groups != null) {
                for (Group group : groups) {
                    if (group.id == groupId) {
                        currentGroup = group;
                        // Заполняем поля данными из базы
                        editNumber.setText(group.number);
                        editFaculty.setText(group.facultyName);
                        break;
                    }
                }
            }
        });
    }

    private void saveGroup() {
        String number = editNumber.getText().toString().trim();
        String faculty = editFaculty.getText().toString().trim();

        if (number.isEmpty() || faculty.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }

        if (groupId == -1) {
            // Новая группа
            Group newGroup = new Group(number, faculty);
            viewModel.insertGroup(newGroup);
            Toast.makeText(this, "Группа добавлена", Toast.LENGTH_SHORT).show();
        } else {
            // Редактирование существующей
            if (currentGroup != null) {
                currentGroup.number = number;
                currentGroup.facultyName = faculty;
                viewModel.updateGroup(currentGroup);
                Toast.makeText(this, "Группа обновлена", Toast.LENGTH_SHORT).show();
            } else {
                // На случай, если currentGroup не загрузился
                Group updatedGroup = new Group(number, faculty);
                updatedGroup.id = groupId;
                viewModel.updateGroup(updatedGroup);
                Toast.makeText(this, "Группа обновлена", Toast.LENGTH_SHORT).show();
            }
        }

        finish(); // Закрыть Activity
    }
}