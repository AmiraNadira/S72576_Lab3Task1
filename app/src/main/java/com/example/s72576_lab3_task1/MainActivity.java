package com.example.s72576_lab3_task1; // NOTE: Your specific package name may vary

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
// Required for implementing the 2-second delay for the Toast in clearText
import android.os.Handler;

public class MainActivity extends AppCompatActivity {
    private EditText edtName;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // LINE 17 in your error: This is where R.layout.activity_main is referenced.
        setContentView(R.layout.activity_main);

        // Link UI objects
        edtName = findViewById(R.id.edtName);
        txtResult = findViewById(R.id.txtResult);
    }

    // 1. Method linked to the "Say Hello" XML button
    public void sayHello(View view) {
        String name = edtName.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter your name",
                    Toast.LENGTH_SHORT).show();
        } else {
            txtResult.setText("Hello, " + name + "!");
        }
    }

    // 2. Method linked to the "Clear" XML button [cite: 71, 72]
    // The View view parameter is MANDATORY for XML onClick binding to work.
    public void clearText(View view) {
        // i. Clear edtname [cite: 73]
        edtName.setText("");
        // ii. Clear txtResult [cite: 74]
        txtResult.setText("");

        // iii. Called Toast with message "Cleared" in 2 seconds [cite: 75]
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Ensure you use MainActivity.this as the context if inside a nested class
                Toast.makeText(MainActivity.this, "Cleared", Toast.LENGTH_SHORT).show();
            }
        }, 2000); // 2000 milliseconds = 2 seconds
    }
}