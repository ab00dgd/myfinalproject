package com.example.myapplicationfinal;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class lay8 extends AppCompatActivity {

    ImageView imgBackToLogin, imgMeals;
    TextView  txtWelcome;
    Button btnProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lay8);

        imgBackToLogin = findViewById(R.id.imageA7);
        imgMeals       = findViewById(R.id.imgMeals);
        txtWelcome     = findViewById(R.id.txtWelcome);
        btnProfile     = findViewById(R.id.btnProfile);

        String name = getIntent().getStringExtra("username");
        if (name != null && !name.trim().isEmpty()) {
            txtWelcome.setText("أهلًا، " + name);
        }

        if (imgBackToLogin != null) {
            imgBackToLogin.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    startActivity(new Intent(lay8.this, lay5.class));
                }
            });
        }

        if (imgMeals != null) {
            imgMeals.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    startActivity(new Intent(lay8.this, lay9.class));
                }
            });
        }

        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Intent i = new Intent(lay8.this, lay12.class);
                i.putExtra("username", name);
                startActivity(i);
            }
        });
    }
}
