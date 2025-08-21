package com.example.myapplicationfinal;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class lay7 extends AppCompatActivity {
    Button buttonCreate, buttonBack;
    EditText etFirst, etLast, etEmail, etPhone, etPass, etPass2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lay7);

        buttonCreate = findViewById(R.id.buttonCreate);
        buttonBack   = findViewById(R.id.buttonBack);

        etFirst = findViewById(R.id.editTextFirstName);
        etLast  = findViewById(R.id.editTextLastName);
        etEmail = findViewById(R.id.editTextEmail);
        etPhone = findViewById(R.id.editTextPhone);
        etPass  = findViewById(R.id.editTextPassword);
        etPass2 = findViewById(R.id.editTextConfirmPassword);

        buttonCreate.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (TextUtils.isEmpty(etFirst.getText())) { etFirst.setError("أدخل الاسم الأول"); return; }
                if (TextUtils.isEmpty(etLast.getText()))  { etLast.setError("أدخل اسم العائلة"); return; }
                if (TextUtils.isEmpty(etEmail.getText())) { etEmail.setError("أدخل الإيميل"); return; }
                if (TextUtils.isEmpty(etPass.getText()))  { etPass.setError("أدخل كلمة المرور"); return; }
                if (!etPass.getText().toString().equals(etPass2.getText().toString())) {
                    etPass2.setError("كلمتا المرور غير متطابقتين"); return;
                }
                String userFull = etFirst.getText().toString().trim() + " " + etLast.getText().toString().trim();
                Intent intent = new Intent(lay7.this, lay8.class);
                intent.putExtra("username", userFull);
                startActivity(intent);
            }
        });

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(lay7.this, lay5.class));
            }
        });
    }
}
