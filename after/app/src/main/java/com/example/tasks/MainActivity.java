package com.example.tasks;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        List<Task> tasks = Arrays.asList(
                new Task(1, "Install Android Studio", true, null),
                new Task(2, "Run the app on an emulator", false, "Friday")
        );

        StringBuilder text = new StringBuilder();
        for (Task task : tasks) {
            text.append(TaskFormatter.summary(task)).append("\n");
        }

        text.append(TaskStats.openCount(tasks)).append(" open");

        TextView view = new TextView(this);
        view.setPadding(48, 96, 48, 48);
        view.setTextSize(18);
        view.setText(text.toString());
        setContentView(view);
    }
}
