package com.example.lab4_intents;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class SecondActivity extends AppCompatActivity {

    private TextView textViewName;
    private DatePicker datePicker;
    private TimePicker timePicker;
    private Button buttonOk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        textViewName = findViewById(R.id.textViewName);
        datePicker = findViewById(R.id.datePicker);
        timePicker = findViewById(R.id.timePicker);
        buttonOk = findViewById(R.id.buttonOk);

        // Получаем имя, переданное из MainActivity
        String name = getIntent().getStringExtra("name");
        if (name != null && !name.isEmpty()) {
            textViewName.setText("Hello, " + name);
        } else {
            textViewName.setText("Hello, Guest");
        }

        buttonOk.setOnClickListener(v -> {
            int day = datePicker.getDayOfMonth();
            int month = datePicker.getMonth();
            int year = datePicker.getYear();
            int hour = timePicker.getHour();
            int minute = timePicker.getMinute();

            Calendar calendar = Calendar.getInstance();
            calendar.set(year, month, day, hour, minute, 0);
            long millis = calendar.getTimeInMillis();

            Intent resultIntent = new Intent();
            resultIntent.putExtra("selected_millis", millis);
            setResult(Activity.RESULT_OK, resultIntent);
            finish();
        });
    }
}