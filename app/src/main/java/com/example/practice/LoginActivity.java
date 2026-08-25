package com.example.practice;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity implements View.OnClickListener {
    EditText editEmailAddress, editPassword;

    TextView txtForgetPassword, txtRegsiter;

    CheckBox rememberMe;

    Button btnLogin;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        findViews(); //should be called only after setting the view

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void findViews(){
        // function that takes the references
        editEmailAddress=findViewById(R.id.editEmailAddress);
        editPassword=findViewById(R.id.editPassword);
        rememberMe=findViewById(R.id.chkRememberme);

        txtForgetPassword=findViewById(R.id.txtForgotPassword);
        btnLogin=findViewById(R.id.btnlogin);
        //toast is a popup
        txtRegsiter=findViewById(R.id.txtRegister);
        txtRegsiter.setOnClickListener(this);
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String emailAddress= editEmailAddress.getText().toString();
                String password= editPassword.getText().toString();
                Toast.makeText(LoginActivity.this, "Email Address: "+ emailAddress + "\nPassword: " + password, Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    public void onClick(View v) {
        if(v.getId() == R.id.txtRegister){
            Intent intent= new Intent(LoginActivity.this, SignupActivity.class);
            startActivity(intent);


        } else if(v.getId() == R.id.btnlogin){
            String emailAddress= editEmailAddress.getText().toString();
            String password= editPassword.getText().toString();
            Toast.makeText(LoginActivity.this, "Email Address: "+ emailAddress + "\nPassword: " + password, Toast.LENGTH_SHORT).show();
        }
    }
}