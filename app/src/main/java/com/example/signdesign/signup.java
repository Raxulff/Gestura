package com.example.signdesign;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class signup extends AppCompatActivity {
    Button b4;

    EditText name,Email,phone,Pass;
    TextView backPage;

    FirebaseDatabase rootNode;
    DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        getSupportActionBar().hide();
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);

        b4 = findViewById(R.id.submit);
        name = findViewById(R.id.username);
        Email = findViewById(R.id.email);
        phone = findViewById(R.id.phone_no);
        Pass = findViewById(R.id.pass);
        backPage = findViewById(R.id.back);


        backPage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(signup.this,login.class);
                startActivity(i);
            }
        });

        b4 .setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        if(!validateName() | !validateEmail()| !validatePassword()| !validatePhoneNo()){
                            return;
                        }

                        rootNode = FirebaseDatabase.getInstance();
                        reference = rootNode.getReference("Details");

                        String regname = name.getText().toString();
                        String regEmail = Email.getText().toString();
                        String regphone = phone.getText().toString();
                        String regPass = Pass.getText().toString();

                        UserHelperClass helperClass = new UserHelperClass(regname,regEmail,regphone,regPass);

                        reference.child(regphone).setValue(helperClass);

                        Intent i = new Intent(signup.this,options.class);
                        startActivity(i);
                    }
                });
    }

    private Boolean validateName(){
        String val = name.getText().toString();

        if(val.isEmpty()){
            name.setError("Field cannot be empty");
            return false;
        }
        else{
            //will remove the error
            name.setError(null);
            return true;
        }
    }

    private Boolean validateEmail(){
        String val = Email.getText().toString();
        String emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+";

        if(val.isEmpty()){
            Email.setError("Field cannot be empty");
            return false;
        }
        else if (!val.matches(emailPattern)) {
            Email.setError("Invalid email address");
            return false;
        }
        else{
            //will remove the error
            Email.setError(null);
            return true;
        }
    }

    private Boolean validatePhoneNo(){
        String val = phone.getText().toString();

        if(val.isEmpty()){
           phone.setError("Field cannot be empty");
            return false;
        }
        else{
            //will remove the error
            phone.setError(null);
            return true;
        }
    }


    private Boolean validatePassword(){
        String val = Pass.getText().toString();
        String passwordVal = "^"+
                "(?=.*[a-zA-Z])"+//any letter
                "(?=.*[@#$%^&+=])"+//at least 1 special char
                "(?=\\S+$)"+//no white spaces
                ".{4,}"+//at least 4 char
                "$";

        if(val.isEmpty()){
            Pass.setError("Field cannot be empty");
            return false;
        }
        else if(!val.matches(passwordVal)){
            Pass.setError("Password is too weak");
            return false;
        }
        else{
            //will remove the error
           Pass.setError(null);
            return true;
        }
    }

}


