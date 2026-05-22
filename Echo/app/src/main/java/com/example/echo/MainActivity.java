package com.example.echo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText edtEcho;
    private Button btnEcho;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtEcho = (EditText) findViewById(R.id.edtEcho);
        btnEcho = (Button) findViewById(R.id.btnEcho);

        btnEcho.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Toast.makeText(getApplicationContext(), edtEcho.getText(), Toast.LENGTH_LONG).show();
            }
        });

        
    }
}