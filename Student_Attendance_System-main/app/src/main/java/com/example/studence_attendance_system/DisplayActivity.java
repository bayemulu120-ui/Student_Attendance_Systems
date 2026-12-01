package com.example.studence_attendance_system;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DisplayActivity extends AppCompatActivity {
TextView fullname,ID,phone,email;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_display);

        fullname=(TextView) findViewById(R.id.fname);
        ID=(TextView) findViewById(R.id.id);
        phone=(TextView) findViewById(R.id.phone);
        email=(TextView) findViewById(R.id.email);

        Intent i=getIntent();

        String getFullName=i.getStringExtra("fullname");
        String getID=i.getStringExtra("id");
        String getEmail=i.getStringExtra("email");
        String getPhone=i.getStringExtra("phone");

        fullname.setText("Full name:" + "  " + getFullName);
        ID.setText("ID:" + "  " + getID);
        phone.setText("Phone number:" + " " + getPhone);
        email.setText("E-mail:" + "  " + getEmail);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}