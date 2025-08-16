package com.example.shopping;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class userprofile extends AppCompatActivity {

    EditText address,username;
    Button logout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_userprofile);

        username = findViewById(R.id.profile_name);
        address = findViewById(R.id.profile_address);
        logout = findViewById(R.id.logout_btn);

        getValue();

    }

    private void getValue(){
        // Retrieve value using same keys and file name
        SharedPreferences sh = getSharedPreferences("profilePg", MODE_PRIVATE);
        // The value will be default as empty string because for
        // the very first time when the app is opened, there is nothing to show
        String currentAddress = sh.getString("addressUser", "");
        String currentName = sh.getString("nameUser","");
        address.setText(currentAddress);
        username.setText(currentName);
    }

    private void saveAddress(){
        // Store data into SharedPreferences
        SharedPreferences sharedPreferences = getSharedPreferences("profilePg",MODE_PRIVATE);
        // Creating an Editor object to edit(write to the file)
        SharedPreferences.Editor editor = sharedPreferences.edit();
        // Storing the key and its value as the data fetched from edittext
        editor.putString("addressUser", address.getText().toString());
        editor.putString("nameUser",username.getText().toString());
        editor.apply();
    }

    public void onBackPressed(){
        super.onBackPressed();
        saveAddress();
    }

    @Override
    protected void onResume() {
        super.onResume();
        SharedPreferences sh = getSharedPreferences("profilePg", MODE_PRIVATE);
        String currentAddress = sh.getString("addressUser", "");
        String currentName = sh.getString("nameUser","");
        address.setText(currentAddress);
        username.setText(currentName);
    }
    
    @Override
    protected void onPause() {
        super.onPause();
        SharedPreferences sharedPreferences = getSharedPreferences("profilePg",MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("addressUser", address.getText().toString());
        editor.putString("nameUser",username.getText().toString());
        editor.putString("logoutAddress", "");
        editor.putString("logoutUser","");
        editor.apply();
    }

    public void con(View view){
        saveAddress();
        finish();
    }

    public void logout(View view){

        AlertDialog.Builder myAlertBuilder = new AlertDialog.Builder(this);
        myAlertBuilder.setTitle("Log out");
        myAlertBuilder.setMessage("Are you sure? (Username and Address will be reset)");

        myAlertBuilder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                finish();
                homepg.home.finish();
                SharedPreferences sh = getSharedPreferences("profilePg", MODE_PRIVATE);
                String logoutAddress = sh.getString("logoutAddress", "");
                String logoutUser = sh.getString("logoutUser","");
                address.setText(logoutAddress);
                username.setText(logoutUser);
            }
        });

        myAlertBuilder.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {

            }
        });
        myAlertBuilder.show();

    }

}