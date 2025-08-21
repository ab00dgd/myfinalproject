package com.example.myapplicationfinal;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class lay12 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lay12);

        TextView tvUser = findViewById(R.id.tvUserName);
        Button btnLogout = findViewById(R.id.btnLogout);

        String name = getIntent().getStringExtra("username");
        if (name != null && !name.trim().isEmpty()) {
            tvUser.setText("اسم المستخدم: " + name);
        } else {
            tvUser.setText("اسم المستخدم: ");
        }

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Intent i = new Intent(lay12.this, lay5.class);
                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(i);
                finish();
            }
        });
    }
}
