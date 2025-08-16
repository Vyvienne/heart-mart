package com.example.shopping;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class adminPg extends AppCompatActivity {

    FirebaseAuth uAuth;
    EditText email,pw;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_pg);
        email = findViewById(R.id.regEm);
        pw = findViewById(R.id.regPw);
        uAuth = FirebaseAuth.getInstance();
    }

    public void addUser(View view){
        String mail = email.getText().toString();
        String pass = pw.getText().toString();
        if (mail.isEmpty() || pass.isEmpty()){
            Toast.makeText(this,"Please do not enter empty strings!", Toast.LENGTH_SHORT).show();
        }
        else{
            uAuth.createUserWithEmailAndPassword(mail,pass).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {
                    if(task.isSuccessful()){
                        Toast.makeText(adminPg.this,"User registered successfully!", Toast.LENGTH_LONG).show();
                    }else{
                        Toast.makeText(adminPg.this,"Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }

    }



}