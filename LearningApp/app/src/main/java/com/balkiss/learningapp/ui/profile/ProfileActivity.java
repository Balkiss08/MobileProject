package com.balkiss.learningapp.ui.profile;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;

import com.balkiss.learningapp.R;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvName, tvEmail, tvRole;
    private Button btnEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvName = findViewById(R.id.tvName);
        tvEmail = findViewById(R.id.tvEmail);
        tvRole = findViewById(R.id.tvRole);
        btnEdit = findViewById(R.id.btnEdit);

        String name = getIntent().getStringExtra("name");
        String email = getIntent().getStringExtra("email");
        String role = getIntent().getStringExtra("role");

        tvName.setText("Nom : " + name);
        tvEmail.setText("Email : " + email);
        tvRole.setText("Rôle : " + role);

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, EditProfileActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("email", email);
            startActivity(intent);
        });
    }
}
