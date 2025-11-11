package com.balkiss.learningapp.ui.profile;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

import com.balkiss.learningapp.R;

public class EditProfileActivity extends AppCompatActivity {

    private EditText etPrenom, etNom, etEmail, etPassword, etTelephone;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        etPrenom = findViewById(R.id.etPrenom);
        etNom = findViewById(R.id.etNom);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etTelephone = findViewById(R.id.etTelephone);
        btnSave = findViewById(R.id.btnSave);

        etPrenom.setText(getIntent().getStringExtra("prenom"));
        etNom.setText(getIntent().getStringExtra("nom"));
        etEmail.setText(getIntent().getStringExtra("email"));
        etPassword.setText(getIntent().getStringExtra("password"));
        etTelephone.setText(getIntent().getStringExtra("telephone"));

        btnSave.setOnClickListener(v -> {
            String newPrenom = etPrenom.getText().toString().trim();
            String newNom = etNom.getText().toString().trim();
            String newEmail = etEmail.getText().toString().trim();
            String newPassword = etPassword.getText().toString().trim();
            String newTelephone = etTelephone.getText().toString().trim();

            if (newPrenom.isEmpty() || newNom.isEmpty() || newEmail.isEmpty()
                    || newPassword.isEmpty() || newTelephone.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "Informations mises à jour avec succès 🎉", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
