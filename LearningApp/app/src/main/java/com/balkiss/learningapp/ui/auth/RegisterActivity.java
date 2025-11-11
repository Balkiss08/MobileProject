package com.balkiss.learningapp.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.balkiss.learningapp.R;

public class RegisterActivity extends AppCompatActivity {

    private EditText etPrenom, etNom, etEmail, etPassword, etTelephone;
    private RadioGroup roleRadioGroup;
    private RadioButton rbStudent, rbTeacher;
    private LinearLayout adminSwitchContainer;
    private Switch switchIsAdmin;
    private Button btnRegister, btnBackLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etPrenom = findViewById(R.id.etPrenom);
        etNom = findViewById(R.id.etNom);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etTelephone = findViewById(R.id.etTelephone);

        roleRadioGroup = findViewById(R.id.roleRadioGroup);
        rbStudent = findViewById(R.id.rbStudent);
        rbTeacher = findViewById(R.id.rbTeacher);

        adminSwitchContainer = findViewById(R.id.adminSwitchContainer);
        switchIsAdmin = findViewById(R.id.switchIsAdmin);

        btnRegister = findViewById(R.id.btnRegister);
        btnBackLogin = findViewById(R.id.btnBackLogin);

        rbTeacher.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                adminSwitchContainer.setVisibility(View.VISIBLE);
            }
        });

        rbStudent.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                adminSwitchContainer.setVisibility(View.GONE);
            }
        });

        btnRegister.setOnClickListener(v -> {
            String prenom = etPrenom.getText().toString().trim();
            String nom = etNom.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String telephone = etTelephone.getText().toString().trim();

            if (prenom.isEmpty() || nom.isEmpty() || email.isEmpty() || password.isEmpty() || telephone.isEmpty()) {
                Toast.makeText(RegisterActivity.this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedRoleId = roleRadioGroup.getCheckedRadioButtonId();
            if (selectedRoleId == -1) {
                Toast.makeText(RegisterActivity.this, "Veuillez sélectionner un rôle", Toast.LENGTH_SHORT).show();
                return;
            }

            String role;
            boolean isAdmin = false;

            if (selectedRoleId == R.id.rbStudent) {
                role = "Étudiant";
            } else {
                role = "Enseignant";
                isAdmin = switchIsAdmin.isChecked();
            }

            String message = "Compte créé : " + prenom + " " + nom +
                    "\nRôle : " + role +
                    (role.equals("Enseignant") ? (isAdmin ? " (Admin)" : " (Non Admin)") : "");

            Toast.makeText(RegisterActivity.this, message, Toast.LENGTH_LONG).show();

            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });

        btnBackLogin.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
