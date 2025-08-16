package com.example.shopping;

import android.content.Intent;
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

public class MainActivity extends AppCompatActivity {

    FirebaseAuth uAuth;
    EditText uMail, uPw;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //INITIALIZE FIREBASE DB
        uAuth = FirebaseAuth.getInstance();
        uMail = findViewById(R.id.userMail);
        uPw = findViewById(R.id.userPassword);
    }

    public void openHome(View view){

        String mail = uMail.getText().toString();
        String pass = uPw.getText().toString();


        if (mail.isEmpty() || pass.isEmpty()){
            Toast.makeText(this,"Please do not enter empty strings!", Toast.LENGTH_SHORT).show();
        }
        else if (mail.equals("admin") && pass.equals("admin")){
            uMail.setText("");
            uPw.setText("");
            startActivity(new Intent(MainActivity.this,adminPg.class));
        }

        else{
            uAuth.signInWithEmailAndPassword(mail,pass).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {
                    if(task.isSuccessful()){
                        Toast.makeText(MainActivity.this,"Welcome back! " + mail, Toast.LENGTH_SHORT).show();
                        //THIS WILL REDIRECT ADMIN TO HOME PAGE
                        uPw.setText("");
                        Intent intent = new Intent(MainActivity.this,homepg.class);
                        intent.putExtra("email",mail);
                        startActivity(intent);
                    }else{
                        Toast.makeText(MainActivity.this,"Error: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }

    }

    @Override
    protected void onStart() {
        super.onStart();
    }
}