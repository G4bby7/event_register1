package com.example.event_register;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etEmail;
    TextView tvStatus;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_main);

        etEmail = findViewById(R.id.etEmail);
        tvStatus = findViewById(R.id.tvStatus);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = etEmail.getText().toString().trim();

                if (email.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Enter your student email first.",
                            Toast.LENGTH_SHORT).show();
                } else {
                    String message = "Registered: " + email;
                    tvStatus.setText(message);
                    Toast.makeText(MainActivity.this, message,
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}