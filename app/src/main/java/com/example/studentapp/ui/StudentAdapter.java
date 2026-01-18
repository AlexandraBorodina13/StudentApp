package com.example.studentapp.ui;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.example.studentapp.R;
import com.example.studentapp.entities.Group;
import com.example.studentapp.entities.Student;
import com.example.studentapp.viewmodel.StudentViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentAdapter extends ArrayAdapter<Student> {
    private Context context;
    private List<Student> originalStudents; // Все студенты
    private List<Student> filteredStudents; // Отфильтрованные для отображения
    private StudentViewModel viewModel;
    private String currentFilter = "";
    private Map<Long, String> groupNames = new HashMap<>(); // Кэш названий групп

    public StudentAdapter(Context context, List<Student> students, StudentViewModel viewModel) {
        super(context, R.layout.item_student, students);
        this.context = context;
        this.originalStudents = new ArrayList<>(students);
        this.filteredStudents = students;
        this.viewModel = viewModel;

        // Загружаем названия групп
        loadGroupNames();
    }

    // Загрузка названий групп в кэш
    private void loadGroupNames() {
        viewModel.getAllGroups().observeForever(new Observer<List<Group>>() {
            @Override
            public void onChanged(List<Group> groups) {
                if (groups != null) {
                    groupNames.clear();
                    for (Group group : groups) {
                        groupNames.put(group.id, group.number + " - " + group.facultyName);
                    }
                    notifyDataSetChanged(); // Обновляем список студентов
                }
            }
        });
    }

    // Метод для получения названия группы по ID
    private String getGroupName(long groupId) {
        String groupName = groupNames.get(groupId);
        return groupName != null ? groupName : "Группа #" + groupId;
    }

    // Метод для фильтрации
    public void filter(String query) {
        currentFilter = query.toLowerCase().trim();
        filteredStudents.clear();

        if (currentFilter.isEmpty()) {
            // Если запрос пустой - показываем всех
            filteredStudents.addAll(originalStudents);
        } else {
            for (Student student : originalStudents) {
                // 1. Поиск по фамилии (без учета регистра)
                boolean matchesLastName = student.lastName.toLowerCase().contains(currentFilter);

                // 2. Поиск по названию группы (без учета регистра)
                String groupName = getGroupName(student.groupId).toLowerCase();
                boolean matchesGroupName = groupName.contains(currentFilter);

                // 3. Если совпадает ИЛИ по фамилии ИЛИ по группе
                if (matchesLastName || matchesGroupName) {
                    filteredStudents.add(student);
                }
            }
        }
        notifyDataSetChanged();
    }

    // Обновить данные
    public void updateData(List<Student> newStudents) {
        originalStudents.clear();
        originalStudents.addAll(newStudents);
        filter(currentFilter);
    }

    @Override
    public int getCount() {
        return filteredStudents.size();
    }

    @Nullable
    @Override
    public Student getItem(int position) {
        return filteredStudents.get(position);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_student, parent, false);
        }

        Student student = filteredStudents.get(position);

        TextView textName = convertView.findViewById(R.id.textStudentName);
        TextView textDetails = convertView.findViewById(R.id.textStudentDetails);
        Button btnEdit = convertView.findViewById(R.id.buttonEditStudent);
        Button btnDelete = convertView.findViewById(R.id.buttonDeleteStudent);

        // Формируем ФИО
        String fullName = student.lastName + " " + student.firstName;
        if (student.middleName != null && !student.middleName.isEmpty()) {
            fullName += " " + student.middleName;
        }

        textName.setText(fullName);

        // КРИТИЧЕСКАЯ СТРОКА: получаем название группы вместо ID
        textDetails.setText("Группа: " + getGroupName(student.groupId) +
                ", Дата: " + student.birthDate);

        // Обработчики кнопок
        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditStudentActivity.class);
            intent.putExtra("STUDENT_ID", student.id);
            context.startActivity(intent);
        });

        btnDelete.setOnClickListener(v -> {
            viewModel.deleteStudent(student);
            Toast.makeText(context, "Студент удален", Toast.LENGTH_SHORT).show();
        });

        return convertView;
    }
}