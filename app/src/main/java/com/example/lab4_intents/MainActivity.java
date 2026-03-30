package com.example.lab4_intents;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button buttonOpen = findViewById(R.id.buttonOpen);
        EditText editTextName = findViewById(R.id.editTextName);

        buttonOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editTextName.getText().toString();
                Toast.makeText(MainActivity.this, "Name: " + name, Toast.LENGTH_SHORT).show();
            }
        });
    }
}