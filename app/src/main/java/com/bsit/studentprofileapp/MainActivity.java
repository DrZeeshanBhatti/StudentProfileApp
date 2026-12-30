package com.bsit.studentprofileapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    TextView tvName, tvDept;
    EditText etName;
    Button btnEdit, btnMarks;
    ImageView imgProfile;

    boolean editing = false; // track edit mode

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Bind views
        tvName = findViewById(R.id.tvName);
        tvDept = findViewById(R.id.tvDept);
        etName = findViewById(R.id.etName);
        btnEdit = findViewById(R.id.btnEdit);
        btnMarks = findViewById(R.id.btnMarks);
        imgProfile = findViewById(R.id.imgProfile);

        //Profile Button OnClick Event
        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!editing) {
                    // Show EditText to change name
                    etName.setVisibility(View.VISIBLE);
                    btnEdit.setText("Save");
                    editing = true;
                } else {
                    // Save updated name
                    String newName = etName.getText().toString().trim();
                    if (!newName.isEmpty()) {
                        tvName.setText(newName);
                    }
                    etName.setVisibility(View.GONE);
                    btnEdit.setText("Edit Profile");
                    editing = false;
                }
            }
        });


        // View Marks button
        btnMarks.setOnClickListener(v ->
                Toast.makeText(this, "Marks: 85/100", Toast.LENGTH_SHORT).show()
        );
    }
}