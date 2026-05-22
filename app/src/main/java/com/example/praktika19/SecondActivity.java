package com.example.praktika19;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity implements InputDialogFragment.OnInputListener {

    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvResult = findViewById(R.id.tvResult);
        Button btnOpenDialog = findViewById(R.id.btnOpenDialog);

        btnOpenDialog.setOnClickListener(v -> {
            InputDialogFragment dialog = new InputDialogFragment();
            dialog.show(getSupportFragmentManager(), "inputDialog");
        });
    }

    @Override
    public void onInput(String text) {
        tvResult.setText("Введено: " + text);
    }
}