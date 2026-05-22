package com.example.praktika19;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView tvDateTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDateTime = findViewById(R.id.tvDateTime);
        Button btnShowDate = findViewById(R.id.btnShowDate);
        Button btnShowTime = findViewById(R.id.btnShowTime);
        Button btnGoToSecond = findViewById(R.id.btnGoToSecond);   // кнопка для перехода

        String currentDateTime = getCurrentDateTime();
        tvDateTime.setText(currentDateTime);


        btnShowDate.setOnClickListener(v -> showDialog("Дата", getCurrentDateOnly()));

        btnShowTime.setOnClickListener(v -> showDialog("Время", getCurrentTimeOnly()));

        btnGoToSecond.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);
        });
    }

    private String getCurrentDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy  HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date());
    }

    private String getCurrentDateOnly() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy", Locale.getDefault());
        return sdf.format(new Date());
    }


    private String getCurrentTimeOnly() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date());
    }


    private void showDialog(String title, String message) {
        new AlertDialog.Builder(MainActivity.this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}
