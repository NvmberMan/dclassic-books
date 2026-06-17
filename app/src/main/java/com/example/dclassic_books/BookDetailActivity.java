package com.example.dclassic_books;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class BookDetailActivity extends AppCompatActivity {

    private EditText etAddress, etPhone;
    private LinearLayout containerAddress, containerPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_book_detail);

        View root = findViewById(R.id.root_detail);
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        String title    = intent.getStringExtra("title");
        String author   = intent.getStringExtra("author");
        String genre    = intent.getStringExtra("genre");
        String synopsis = intent.getStringExtra("synopsis");
        String coverFile = intent.getStringExtra("coverFile");

        ImageView imgCover = findViewById(R.id.img_cover);
        if (coverFile != null) {
            BitmapCache.load(this, coverFile, bitmap -> {
                if (bitmap != null) imgCover.setImageBitmap(bitmap);
            });
        }

        ((TextView) findViewById(R.id.tv_title)).setText(title != null ? title : "");
        ((TextView) findViewById(R.id.tv_author)).setText("by " + (author != null ? author : ""));
        ((TextView) findViewById(R.id.tv_genre)).setText(genre != null ? genre.toUpperCase() : "");
        ((TextView) findViewById(R.id.tv_synopsis)).setText(synopsis != null ? synopsis : "");

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        etAddress = findViewById(R.id.et_address);
        etPhone = findViewById(R.id.et_phone);
        containerAddress = findViewById(R.id.container_address);
        containerPhone = findViewById(R.id.container_phone);

        ((Button) findViewById(R.id.btn_buy)).setOnClickListener(v -> attemptPurchase());

        NavUtil.setActiveNav(this, R.id.nav_books);
        findViewById(R.id.nav_home).setOnClickListener(v -> goToHome());
        findViewById(R.id.nav_books).setOnClickListener(v -> finish());
        findViewById(R.id.nav_store).setOnClickListener(v -> goToStores());
    }

    private void attemptPurchase() {
        String address = etAddress.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        boolean valid = true;

        if (address.isEmpty()) {
            containerAddress.setBackground(getDrawable(R.drawable.bg_input_error));
            showErrorDialog(getString(R.string.error_address_required));
            valid = false;
        } else {
            containerAddress.setBackground(getDrawable(R.drawable.bg_input_field));
        }

        if (phone.isEmpty()) {
            containerPhone.setBackground(getDrawable(R.drawable.bg_input_error));
            if (valid) showErrorDialog(getString(R.string.error_phone_required));
            valid = false;
        } else if (!phone.matches("[0-9]+")) {
            containerPhone.setBackground(getDrawable(R.drawable.bg_input_error));
            if (valid) showErrorDialog(getString(R.string.error_phone_format));
            valid = false;
        } else {
            containerPhone.setBackground(getDrawable(R.drawable.bg_input_field));
        }

        if (valid) {
            new AlertDialog.Builder(this)
                .setTitle(getString(R.string.dialog_success_title))
                .setMessage(getString(R.string.dialog_success_msg))
                .setPositiveButton(getString(R.string.dialog_ok), (dialog, which) -> finish())
                .setCancelable(false)
                .show();
        }
    }

    private void showErrorDialog(String message) {
        new AlertDialog.Builder(this)
            .setTitle(getString(R.string.dialog_error_title))
            .setMessage(message)
            .setPositiveButton(getString(R.string.dialog_ok), null)
            .show();
    }

    private void goToHome() {
        Intent intent = new Intent(this, HomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
    }

    private void goToStores() {
        startActivity(new Intent(this, StoresActivity.class));
    }
}
