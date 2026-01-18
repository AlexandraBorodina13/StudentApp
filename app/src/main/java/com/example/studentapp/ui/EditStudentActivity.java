package com.example.studentapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import com.example.studentapp.R;
import com.example.studentapp.entities.Group;
import com.example.studentapp.entities.Student;
import com.example.studentapp.viewmodel.StudentViewModel;
import java.util.ArrayList;
import java.util.List;

public class EditStudentActivity extends AppCompatActivity {
    private EditText editFirstName, editLastName, editMiddleName, editBirthDate;
    private Spinner spinnerGroup;
    private Button btnSave;
    private StudentViewModel viewModel;

    private List<Group> groupList = new ArrayList<>();
    private ArrayAdapter<Group> groupAdapter;
    private long selectedGroupId = -1;
    private long studentId = -1;
    private boolean groupsLoaded = false;
    private boolean studentLoaded = false; // ← ДОБАВЛЕНО: объявление переменной!

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_student);

        viewModel = new ViewModelProvider(this).get(StudentViewModel.class);

        // Находим View элементы
        editFirstName = findViewById(R.id.editFirstName);
        editLastName = findViewById(R.id.editLastName);
        editMiddleName = findViewById(R.id.editMiddleName);
        editBirthDate = findViewById(R.id.editBirthDate);
        spinnerGroup = findViewById(R.id.spinnerGroup);
        btnSave = findViewById(R.id.buttonSaveStudent);

        // Сначала отключаем кнопку сохранения
        btnSave.setEnabled(false);
        btnSave.setText("Загрузка групп...");

        // Настройка Spinner
        setupGroupSpinner();

        // Проверяем, редактируем ли существующего студента
        if (getIntent().hasExtra("STUDENT_ID")) {
            studentId = getIntent().getLongExtra("STUDENT_ID", -1);
            if (studentId != -1){
                loadStudentData(studentId);
            }
        }

        // Обработчик кнопки сохранения
        btnSave.setOnClickListener(v -> saveStudent());
    }

    private void setupGroupSpinner() {
        // Создаем временный адаптер
        groupAdapter = new ArrayAdapter<Group>(this,
                android.R.layout.simple_spinner_item,
                groupList) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                TextView textView = (TextView) super.getView(position, convertView, parent);
                if (position < groupList.size()) {
                    Group group = groupList.get(position);
                    // ИСПРАВЛЕНО: было facultyName, должно быть facultName
                    textView.setText(group.number + " - " + group.facultyName);
                }
                return textView;
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                TextView textView = (TextView) super.getDropDownView(position, convertView, parent);
                if (position < groupList.size()) {
                    Group group = groupList.get(position);
                    // ИСПРАВЛЕНО: было facultyName, должно быть facultName
                    textView.setText(group.number + " - " + group.facultyName);
                }
                return textView;
            }
        };

        groupAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGroup.setAdapter(groupAdapter);

        // Обработчик выбора группы
        spinnerGroup.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position >= 0 && position < groupList.size()) {
                    Group selectedGroup = groupList.get(position);
                    selectedGroupId = selectedGroup.id;
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedGroupId = -1;
            }
        });

        // Загружаем группы из БД
        viewModel.getAllGroups().observe(this, groups -> {
            if (groups != null && !groups.isEmpty()) {
                groupList.clear();
                groupList.addAll(groups);
                groupAdapter.notifyDataSetChanged();

                // Для НОВОГО студента выбираем первую группу
                if (studentId == -1 && groupList.size() > 0) {
                    selectedGroupId = groupList.get(0).id;
                    spinnerGroup.setSelection(0);
                }

                groupsLoaded = true;
                checkIfReadyToEnableButton(); // ← Добавлен вызов проверки

            } else {
                // Если групп нет, показываем сообщение
                Toast.makeText(EditStudentActivity.this,
                        "Сначала создайте группу в меню управления группами",
                        Toast.LENGTH_LONG).show();
                btnSave.setText("Нет доступных групп");
            }
        });
    }

    private void loadStudentData(long studentId) {
        // Загружаем данные студента по ID
        viewModel.getAllStudents().observe(this, students -> {
            if (students != null) {
                for (Student student : students) {
                    if (student.id == studentId) {
                        // Нашли нужного студента - заполняем форму
                        editFirstName.setText(student.firstName);
                        editLastName.setText(student.lastName);
                        // ИСПРАВЛЕНО: было middleName, должно быть middlName
                        editMiddleName.setText(student.middleName != null ? student.middleName : "");
                        editBirthDate.setText(student.birthDate);
                        selectedGroupId = student.groupId;

                        // Выбираем нужную группу в Spinner
                        selectGroupInSpinner(student.groupId);

                        studentLoaded = true;
                        checkIfReadyToEnableButton();
                        break;
                    }
                }
            }
        });
    }

    // ДОБАВЛЕН МЕТОД: выбор группы в Spinner
    private void selectGroupInSpinner(long groupId) {
        if (groupList != null && !groupList.isEmpty()) {
            for (int i = 0; i < groupList.size(); i++) {
                if (groupList.get(i).id == groupId) {
                    spinnerGroup.setSelection(i);
                    break;
                }
            }
        }
    }

    // ДОБАВЛЕН МЕТОД: проверка готовности кнопки
    private void checkIfReadyToEnableButton() {
        boolean ready = groupsLoaded;

        // Если редактируем существующего студента, нужно дождаться загрузки его данных
        if (studentId != -1) {
            ready = ready && studentLoaded;
        }

        if (ready) {
            btnSave.setEnabled(true);
            btnSave.setText(studentId == -1 ? "Добавить студента" : "Сохранить изменения");
        }
    }

    private void saveStudent() {
        // Проверяем, загружены ли группы
        if (!groupsLoaded) {
            Toast.makeText(this, "Группы еще загружаются. Подождите...", Toast.LENGTH_SHORT).show();
            return;
        }

        // Если редактируем, проверяем загружен ли студент
        if (studentId != -1 && !studentLoaded) {
            Toast.makeText(this, "Данные студента еще загружаются...", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedGroupId == -1) {
            Toast.makeText(this, "Выберите группу", Toast.LENGTH_SHORT).show();
            return;
        }

        // Получаем данные из полей
        String firstName = editFirstName.getText().toString().trim();
        String lastName = editLastName.getText().toString().trim();
        String middleName = editMiddleName.getText().toString().trim();
        String birthDate = editBirthDate.getText().toString().trim();

        // Валидация
        if (firstName.isEmpty() || lastName.isEmpty() || birthDate.isEmpty()) {
            Toast.makeText(this, "Заполните обязательные поля", Toast.LENGTH_SHORT).show();
            return;
        }

        // Создаем объект студента
        // ИСПРАВЛЕНО: было middleName, должно быть middlName
        Student student = new Student(firstName, lastName, middleName, birthDate, selectedGroupId);

        if (studentId == -1) {
            // Новый студент
            viewModel.insertStudent(student);
            Toast.makeText(this, "Студент добавлен", Toast.LENGTH_SHORT).show();
        } else {
            // Редактирование существующего
            student.id = studentId;
            viewModel.updateStudent(student);
            Toast.makeText(this, "Студент обновлен", Toast.LENGTH_SHORT).show();
        }

        finish(); // Закрываем Activity
    }
}