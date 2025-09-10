package com.example.assess03_taglejonercleeved;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class SecondActivity extends AppCompatActivity {

    TextView tvGreeting, tvAge;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvGreeting = findViewById(R.id.textGreeting);
        tvAge = findViewById(R.id.tvAge);
        btnBack = findViewById(R.id.btnBack);

        // ✅ Use the same keys as MainActivity
        String name = getIntent().getStringExtra("USER_NAME");
        String birthdate = getIntent().getStringExtra("USER_BIRTHDATE");
        String sex = getIntent().getStringExtra("USER_SEX");

        // Greeting with prefix
        String prefix;
        if ("Female".equalsIgnoreCase(sex)) {
            prefix = "Ms. ";
        } else if ("Male".equalsIgnoreCase(sex)) {
            prefix = "Mr. ";
        } else {
            prefix = ""; // fallback if sex is missing
        }

        if (name != null && !name.trim().isEmpty()) {
            tvGreeting.setText("Hi, " + prefix + name + ".");
        } else {
            tvGreeting.setText("Hi, " + prefix + "Guest");
        }

        // Age calculation only if birthdate is provided
        if (birthdate != null && !birthdate.trim().isEmpty()) {
            int age = calculateAge(birthdate);
            tvAge.setText("Your Age is: " + age);
        } else {
            tvAge.setText("Birthdate not provided");
        }

        // Back button → return to MainActivity
        btnBack.setOnClickListener(v -> finish());
    }

    private int calculateAge(String birthdate) {
        SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy");
        try {
            Date dob = sdf.parse(birthdate);
            if (dob == null) return 0;

            Calendar dobCal = Calendar.getInstance();
            dobCal.setTime(dob);

            Calendar today = Calendar.getInstance();
            int age = today.get(Calendar.YEAR) - dobCal.get(Calendar.YEAR);

            if (today.get(Calendar.DAY_OF_YEAR) < dobCal.get(Calendar.DAY_OF_YEAR)) {
                age--;
            }
            return age;
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
