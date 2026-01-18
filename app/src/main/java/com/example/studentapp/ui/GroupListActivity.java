package com.example.studentapp.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import com.example.studentapp.R;
import com.example.studentapp.entities.Group;
import com.example.studentapp.viewmodel.StudentViewModel;
import java.util.ArrayList;
import java.util.List;

public class GroupListActivity extends AppCompatActivity {
    private StudentViewModel viewModel;
    private ListView listView;
    private GroupAdapter adapter;
    private List<Group> groupList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_group_list);

        // Инициализация
        listView = findViewById(R.id.listViewGroups);
        Button btnAdd = findViewById(R.id.buttonAddGroup);
        viewModel = new ViewModelProvider(this).get(StudentViewModel.class);

        // Создаем адаптер
        adapter = new GroupAdapter(this, groupList, viewModel);
        listView.setAdapter(adapter);

        // Кнопка добавления новой группы
        btnAdd.setOnClickListener(v -> {
            // Открываем экран добавления (пока без данных)
            Intent intent = new Intent(GroupListActivity.this, EditGroupActivity.class);
            startActivity(intent);
        });

        // Наблюдение за данными
        viewModel.getAllGroups().observe(this, groups -> {
            if (groups != null) {
                groupList.clear();
                groupList.addAll(groups);
                adapter.notifyDataSetChanged();
            }
        });
    }
}