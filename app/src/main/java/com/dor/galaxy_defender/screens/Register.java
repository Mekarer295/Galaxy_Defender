package com.dor.galaxy_defender.screens;



import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.dor.galaxy_defender.R;
import com.dor.galaxy_defender.model.User;


public class Register extends AppCompatActivity implements View.OnClickListener {
    EditText etUserName,etPassword,etEmail;
    Button signup;
    String PasswordSignUp, UsernameSignUp, EmailSignUp;
    TextView MoveToSignInPage;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            androidx.core.graphics.Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

MoveToSignInPage=findViewById(R.id.SignInPage);

        signup.setOnClickListener(this);
        MoveToSignInPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                        Intent IntentSignUp=new Intent(Register.this, LogIn.class);
                        startActivity(IntentSignUp);


            }
        });

    }

    private void initviews()
    {

        etUserName=findViewById(R.id.et_Username);
        etPassword=findViewById(R.id.et_Password);
        etEmail=findViewById(R.id.et_Email);


        signup =findViewById(R.id.Btn_signup);
    }

    @Override
    public void onClick(View v) {
        if (v == signup) {


            PasswordSignUp = etPassword.getText().toString();

            UsernameSignUp = etUserName.getText().toString();
            EmailSignUp = etEmail.getText().toString();
            if (!PasswordSignUp.isEmpty() && !UsernameSignUp.isEmpty()) {
                User user1 = new User("", PasswordSignUp, UsernameSignUp, EmailSignUp) {

                };
                Intent intent1 = new Intent(this, LogIn.class);

                intent1.putExtra("Username", UsernameSignUp.toString());
                intent1.putExtra("Password", PasswordSignUp.toString());
                startActivity(intent1);

            } else if (!EmailSignUp.contains("@gmail.com")) {
                Toast.makeText(this, "Email is not vailid", Toast.LENGTH_SHORT).show();

            } else {
                Toast.makeText(this, "All fields must be filled", Toast.LENGTH_SHORT).show();
            }


        }


    }


}


