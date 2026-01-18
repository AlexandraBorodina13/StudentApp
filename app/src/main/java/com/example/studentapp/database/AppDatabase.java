package com.example.studentapp.database;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import android.content.Context;
import com.example.studentapp.dao.StudentDao;
import com.example.studentapp.dao.GroupDao;
import com.example.studentapp.entities.Student;
import com.example.studentapp.entities.Group;

@Database(
        entities = {Group.class, Student.class},
        version = 2,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase{
    public abstract GroupDao groupDao();
    public abstract StudentDao studentDao();

    private static volatile AppDatabase INSTANCE;

    public static AppDatabase getDatabase(final Context context){
        if (INSTANCE == null){
            synchronized (AppDatabase.class){
                if (INSTANCE == null){
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "student_database"
                    ).fallbackToDestructiveMigration().build();
                }
            }
        }
        return INSTANCE;
    }

}
