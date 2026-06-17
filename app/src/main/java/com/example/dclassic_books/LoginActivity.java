package com.example.dclassic_books;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private TextView tvUsernameError, tvPasswordError;
    private LinearLayout containerUsername, containerPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_login);

        View root = findViewById(R.id.root_login);
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        tvUsernameError = findViewById(R.id.tv_username_error);
        tvPasswordError = findViewById(R.id.tv_password_error);
        containerUsername = findViewById(R.id.container_username);
        containerPassword = findViewById(R.id.container_password);
        btnLogin = findViewById(R.id.btn_login);

        etUsername.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable s) {
                if (s.toString().trim().isEmpty()) {
                    showUsernameError(getString(R.string.error_username_required));
                } else {
                    hideUsernameError();
                }
            }
            public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            public void onTextChanged(CharSequence s, int st, int b, int c) {}
        });

        etPassword.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable s) {
                validatePassword(s.toString());
            }
            public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            public void onTextChanged(CharSequence s, int st, int b, int c) {}
        });

        btnLogin.setOnClickListener(v -> attemptLogin());
    }

    private void showUsernameError(String message) {
        tvUsernameError.setText(message);
        tvUsernameError.setVisibility(View.VISIBLE);
        containerUsername.setBackground(getDrawable(R.drawable.bg_input_error));
    }

    private void hideUsernameError() {
        tvUsernameError.setVisibility(View.GONE);
        containerUsername.setBackground(getDrawable(R.drawable.bg_input_field));
    }

    private boolean validatePassword(String password) {
        if (password.trim().isEmpty()) {
            tvPasswordError.setText(getString(R.string.error_password_required));
            tvPasswordError.setVisibility(View.VISIBLE);
            containerPassword.setBackground(getDrawable(R.drawable.bg_input_error));
            return false;
        } else if (!password.trim().matches("[a-zA-Z0-9]+")) {
            tvPasswordError.setText(getString(R.string.error_password_format));
            tvPasswordError.setVisibility(View.VISIBLE);
            containerPassword.setBackground(getDrawable(R.drawable.bg_input_error));
            return false;
        } else {
            tvPasswordError.setVisibility(View.GONE);
            containerPassword.setBackground(getDrawable(R.drawable.bg_input_field));
            return true;
        }
    }

    private void attemptLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        boolean usernameValid = true;
        boolean passwordValid = true;

        if (username.isEmpty()) {
            showUsernameError(getString(R.string.error_username_required));
            usernameValid = false;
        } else {
            hideUsernameError();
        }

        if (!validatePassword(password)) {
            passwordValid = false;
        }

        if (usernameValid && passwordValid) {
            SharedPreferences prefs = getSharedPreferences("dc_prefs", MODE_PRIVATE);
            prefs.edit().putString("username", username).apply();

            Intent intent = new Intent(this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        }
    }
}
