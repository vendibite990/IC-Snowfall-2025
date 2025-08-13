package com.example.IC;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Dev extends AppCompatActivity {

    private TextView textView1, textView2, textView3,editMobile,textMobile,saveButton,textviewph,adminbtn;
    private EditText editText1, editText2, editText3;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        if (getSupportActionBar()!=null){
            getSupportActionBar().hide();
        }
        setContentView(R.layout.activity_dev);
        textviewph= findViewById(R.id.moid);
        textMobile = findViewById(R.id.phone); // TextView for label (not needed to update, but here for reference)
        saveButton = findViewById(R.id.save_button); // Button to save mobile number
        adminbtn = findViewById(R.id.home);


        // Initialize TextViews
        textView1 = findViewById(R.id.email_label);
        textView2 = findViewById(R.id.password_label);

        // Initialize EditTexts
        editText1 = findViewById(R.id.editemail);
        editText2 = findViewById(R.id.editpass);
        adminbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to the main screen
                Intent intent = new Intent(Dev.this, Admin.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish(); // This will finish the current activity and remove it from the back stack
            }
        });

        SharedPreferences sharedPreferences = getSharedPreferences("p006", MODE_PRIVATE);
        String savedPhone = sharedPreferences.getString("phone", "");
        textviewph.setText(savedPhone);  // Display the saved mobile number if exists
        saveButton.setOnClickListener(view -> {
            String mobileNumber = textviewph.getText().toString();

            // Validate the mobile number length (10 digits)
            if (mobileNumber.length() == 10) {
                // Save the mobile number using SharedPreferences
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("phone", mobileNumber);
                editor.apply();  // Apply changes

                Toast.makeText(this, "Mobile number saved!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Please enter a valid 10-digit mobile number.", Toast.LENGTH_SHORT).show();
            }
        });

    }
}