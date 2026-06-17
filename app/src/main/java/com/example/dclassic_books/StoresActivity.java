package com.example.dclassic_books;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class StoresActivity extends AppCompatActivity {

    private LinearLayout dropdownMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_stores);

        View root = findViewById(R.id.root_stores);
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // Dropdown menu
        dropdownMenu = findViewById(R.id.dropdown_menu);
        View btnMenu = findViewById(R.id.btn_menu);
        btnMenu.setOnClickListener(v -> toggleMenu());

        TextView menuHome = findViewById(R.id.menu_home);
        menuHome.setOnClickListener(v -> { closeMenu(); goToHome(); });
        TextView menuBooks = findViewById(R.id.menu_books);
        menuBooks.setOnClickListener(v -> { closeMenu(); goToBooks(); });
        TextView menuLogout = findViewById(R.id.menu_logout);
        menuLogout.setOnClickListener(v -> { closeMenu(); logout(); });

        // Bottom nav
        NavUtil.setActiveNav(this, R.id.nav_store);
        findViewById(R.id.nav_home).setOnClickListener(v -> goToHome());
        findViewById(R.id.nav_books).setOnClickListener(v -> goToBooks());
        findViewById(R.id.nav_store).setOnClickListener(v -> {});

        root.setOnClickListener(v -> closeMenu());
    }

    private void toggleMenu() {
        if (dropdownMenu.getVisibility() == View.VISIBLE) closeMenu();
        else dropdownMenu.setVisibility(View.VISIBLE);
    }

    private void closeMenu() {
        dropdownMenu.setVisibility(View.GONE);
    }

    private void goToHome() {
        Intent intent = new Intent(this, HomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
    }

    private void goToBooks() {
        startActivity(new Intent(this, BooksActivity.class));
    }

    private void logout() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}
