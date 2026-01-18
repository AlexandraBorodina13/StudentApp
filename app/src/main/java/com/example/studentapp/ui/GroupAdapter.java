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
import com.example.studentapp.R;
import com.example.studentapp.entities.Group;
import com.example.studentapp.viewmodel.StudentViewModel;
import java.util.List;

public class GroupAdapter extends ArrayAdapter<Group> {
    private Context context;
    private List<Group> groups;
    private StudentViewModel viewModel;

    public GroupAdapter(Context context, List<Group> groups, StudentViewModel viewModel) {
        super(context, R.layout.item_group, groups);
        this.context = context;
        this.groups = groups;
        this.viewModel = viewModel;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_group, parent, false);
        }

        Group group = groups.get(position);

        TextView textNumber = convertView.findViewById(R.id.textGroupNumber);
        TextView textFaculty = convertView.findViewById(R.id.textFacultyName);
        Button btnEdit = convertView.findViewById(R.id.buttonEditGroup);
        Button btnDelete = convertView.findViewById(R.id.buttonDeleteGroup);

        textNumber.setText(group.number);
        textFaculty.setText(group.facultyName);

        // Обработчик редактирования
        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditGroupActivity.class);
            intent.putExtra("GROUP_ID", group.id);
            context.startActivity(intent);
        });

        // Обработчик удаления
        btnDelete.setOnClickListener(v -> {
            // Проверка: есть ли студенты в группе?
            // Это нужно сделать в Repository, но пока упростим
            viewModel.deleteGroup(group);
            Toast.makeText(context, "Группа удалена", Toast.LENGTH_SHORT).show();
        });

        return convertView;
    }
}