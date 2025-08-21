package com.example.myapplicationfinal;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class lay5 extends AppCompatActivity {

    private EditText etUser, etPass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lay5);

        etUser = findViewById(R.id.editTextUsername);
        etPass = findViewById(R.id.editTextPassword);

        Button loginBtn = findViewById(R.id.buttonLogin);
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String user = etUser.getText().toString().trim();
                String pass = etPass.getText().toString().trim();

                if (TextUtils.isEmpty(user)) {
                    etUser.setError("أدخل اسم المستخدم");
                    return;
                }
                if (TextUtils.isEmpty(pass)) {
                    etPass.setError("أدخل كلمة المرور");
                    return;
                }

                Intent intent = new Intent(lay5.this, lay8.class);
                intent.putExtra("username", user);
                startActivity(intent);
            }
        });

        TextView forgotPass = findViewById(R.id.textForgotPassword);
        forgotPass.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(lay5.this, lay6.class));
            }
        });


        TextView createAcc = findViewById(R.id.textCreateAccount);
        createAcc.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(lay5.this, lay7.class));
            }
        });
    }
}
