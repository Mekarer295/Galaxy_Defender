package com.dor.galaxy_defender.model;



import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.dor.galaxy_defender.R;



public class Register extends AppCompatActivity implements View.OnClickListener {
    EditText etUserName,etPassword,etEmail;
    Button signin;
    String Password,Username,Email;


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

        etUserName=findViewById(R.id.et_Username);
        etPassword=findViewById(R.id.et_Password);
        etEmail=findViewById(R.id.et_Email);


        signin=findViewById(R.id.Btn_signin);
        signin.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        if (v == signin) {


            Password = etPassword.getText().toString();

            Username = etUserName.getText().toString();
            Email = etEmail.getText().toString();
            if (!Password.isEmpty() && !Username.isEmpty()) {
                User user1 = new User("", Password, Username, Email) {

                };
                Intent intent1 = new Intent(this, LogIn.class);
                intent1.putExtra("User", user1.toString());
                startActivity(intent1);

            } else if (!Email.contains("@gmail.com")) {
                Toast.makeText(this, "Email is not vailid", Toast.LENGTH_SHORT).show();

            } else {
                Toast.makeText(this, "All fields must be filled", Toast.LENGTH_SHORT).show();
            }

        }


    }


}


