package com.example.studence_attendance_system;

import android.annotation.SuppressLint;
import android.app.SearchManager;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {
Button register,search;
EditText fullName,ID,email,phone;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        fullName=(EditText) findViewById(R.id.fname);
        ID=(EditText) findViewById(R.id.studID);
        email=(EditText) findViewById(R.id.email);
        phone=(EditText) findViewById(R.id.phone);
        register=(Button) findViewById(R.id.reg);
        search=(Button) findViewById(R.id.search);

        register.setOnClickListener(v -> {

            String getFullname=fullName.getText().toString();
            String getID=ID.getText().toString();
            String getEmail=email.getText().toString();
            String getPhone=phone.getText().toString();

            Intent i = new Intent(RegisterActivity.this, DisplayActivity.class);

            i.putExtra("fullname",getFullname);
            i.putExtra("id",getID);
            i.putExtra("email",getEmail);
            i.putExtra("phone",getPhone);

            startActivity(i);
        });

        search.setOnClickListener(v -> {

            Intent i=new Intent(Intent.ACTION_WEB_SEARCH);
            String query="Software engineering";
            String cs="computer";

            i.putExtra(SearchManager.QUERY,cs);
            startActivity(i);
        });






            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}