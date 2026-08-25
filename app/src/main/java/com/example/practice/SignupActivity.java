package com.example.practice;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class SignupActivity extends AppCompatActivity {

    EditText editName, editEmail, editPassword, editConfirmPassword;
    CheckBox chkTerm;
    AppCompatButton btnSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.new_activity_signup);
        findViews();

    }

    private void findViews() {

        editName = findViewById(R.id.name);
        editEmail = findViewById(R.id.email);
        editPassword = findViewById(R.id.pass);
        editConfirmPassword = findViewById(R.id.confirm_password);

        chkTerm = findViewById(R.id.chkTerm);
        btnSignup = findViewById(R.id.btnSignup);

        btnSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String name = editName.getText().toString();
                String email = editEmail.getText().toString();
                String password = editPassword.getText().toString();
                String confirmPassword = editConfirmPassword.getText().toString();

                Toast.makeText(
                        SignupActivity.this,
                        "Signup successful!\nWelcome " + name,
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}