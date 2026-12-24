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
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.dor.galaxy_defender.R;

public class LogIn extends AppCompatActivity implements View.OnClickListener {
 TextView SignupPage;
 Button MoveToMain;
 EditText etPasswordLogIn, etUsernameLogIn;

 String  passwordLogIn,username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_log_in);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        SignupPage=findViewById(R.id.SignInPage);
        SignupPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent IntentSignUp=new Intent(LogIn.this, Register.class);
                startActivity(IntentSignUp);
            }
        });
        MoveToMain=findViewById(R.id.Btn_signin);
        MoveToMain.setOnClickListener(this);
        etPasswordLogIn =findViewById(R.id.et_Password);
        etUsernameLogIn =findViewById(R.id.et_Username);
    }

    @Override
    public void onClick(View v) {
        if (v ==MoveToMain) {


            passwordLogIn = etPasswordLogIn.getText().toString();
            username= etUsernameLogIn.getText().toString();


            if (passwordLogIn.isEmpty() )
            {



                Toast.makeText(this, "Enter the password", Toast.LENGTH_SHORT).show();
            }
            else if(username.isEmpty())
            {
                Toast.makeText(this, "Enter the username", Toast.LENGTH_SHORT).show();
            }

        }
        Intent MoveMain = new Intent(LogIn.this, MainActivity.class);
        startActivity(MoveMain);
    }
}