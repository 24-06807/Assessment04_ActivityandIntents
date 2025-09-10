package com.example.assess03_taglejonercleeved;

import androidx.appcompat.app.AppCompatActivity;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText etName, etBirthdate;
    Spinner spinnerSex;
    Button btnNext;
    Calendar calendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI elements
        etName = findViewById(R.id.etName);
        etBirthdate = findViewById(R.id.etBirthdate);
        spinnerSex = findViewById(R.id.spinnerSex);
        btnNext = findViewById(R.id.btnNext);

        // Spinner options
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.sex_array,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSex.setAdapter(adapter);

        // Date Picker for Birthdate
        etBirthdate.setOnClickListener(v -> {
            calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker = new DatePickerDialog(
                    MainActivity.this,
                    (view, y, m, d) -> etBirthdate.setText((m + 1) + "/" + d + "/" + y),
                    year, month, day
            );
            datePicker.show();
        });

        // Button click → send data to SecondActivity
        btnNext.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String birthdate = etBirthdate.getText().toString().trim();
            String sex = spinnerSex.getSelectedItem() != null
                    ? spinnerSex.getSelectedItem().toString()
                    : "";

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("USER_NAME", name);
            intent.putExtra("USER_BIRTHDATE", birthdate);
            intent.putExtra("USER_SEX", sex);

            startActivity(intent);
        });
    }
}
