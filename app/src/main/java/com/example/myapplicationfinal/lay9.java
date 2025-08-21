package com.example.myapplicationfinal;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class lay9 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lay9);

        Button btnAddShawarma = findViewById(R.id.btnAddShawarma);
        Button btnAddPizza    = findViewById(R.id.btnAddPizza);
        Button btnAddBurger   = findViewById(R.id.btnAddBurger);


        Button btnBack = findViewById(R.id.btnBack);

        View.OnClickListener goToLay10 = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(lay9.this, lay10.class);
                startActivity(i);
            }
        };

        btnAddShawarma.setOnClickListener(goToLay10);
        btnAddPizza.setOnClickListener(goToLay10);
        btnAddBurger.setOnClickListener(goToLay10);


        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent backIntent = new Intent(lay9.this, lay8.class);
                startActivity(backIntent);
                finish();
            }
        });
    }
}
