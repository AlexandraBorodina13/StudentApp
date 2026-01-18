package com.example.studentapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.studentapp.ui.GroupListActivity;
import com.example.studentapp.ui.StudentListActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnToGroups = findViewById(R.id.buttonGoToGroups);
        btnToGroups.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GroupListActivity.class);
            startActivity(intent);
        });
        // Добавьте в onCreate:
        Button btnToStudents = findViewById(R.id.buttonGoToStudents);
        btnToStudents.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, StudentListActivity.class);
            startActivity(intent);
        });
    }
}