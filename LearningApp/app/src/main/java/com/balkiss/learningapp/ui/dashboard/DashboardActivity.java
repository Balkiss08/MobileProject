package com.balkiss.learningapp.ui.dashboard;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;
import android.view.View;

import com.balkiss.learningapp.R;
import com.balkiss.learningapp.data.models.Role;
import com.balkiss.learningapp.ui.auth.LoginActivity;

public class DashboardActivity extends AppCompatActivity {

    private Button btnLogout;
    private TextView tvWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnLogout = findViewById(R.id.btnLogout);
        tvWelcome = findViewById(R.id.tvWelcome);

        String roleName = getIntent().getStringExtra("userRole");

        if (roleName != null) {
            Role role = Role.valueOf(roleName);

            switch (role) {
                case ADMIN:
                    tvWelcome.setText("👋 Bonjour Admin !");
                    break;
                case TEACHER:
                    tvWelcome.setText("👋 Bonjour Enseignant !");
                    break;
                case STUDENT:
                    tvWelcome.setText("👋 Bonjour Étudiant !");
                    break;
                default:
                    tvWelcome.setText("👋 Bonjour !");
                    break;
            }
        } else {
            tvWelcome.setText("👋 Bonjour !");
        }

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DashboardActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
