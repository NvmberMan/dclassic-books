package com.example.dclassic_books;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class BooksActivity extends AppCompatActivity {

    private boolean showingFiction = false;
    private BookAdapter adapter;
    private List<BookModel> filteredBooks = new ArrayList<>();
    private List<BookModel> allFiction;
    private List<BookModel> allNonFiction;
    private String searchQuery = "";
    private LinearLayout dropdownMenu;
    private TextView tabNonfiction, tabFiction;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_books);

        View root = findViewById(R.id.root_books);
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        BookRepository.BookData data = BookRepository.getBooks(this);
        allFiction = data.fiction;
        allNonFiction = data.nonFiction;

        // Dropdown menu
        dropdownMenu = findViewById(R.id.dropdown_menu);
        View btnMenu = findViewById(R.id.btn_menu);
        btnMenu.setOnClickListener(v -> toggleMenu());

        TextView menuHome = findViewById(R.id.menu_home);
        menuHome.setOnClickListener(v -> { closeMenu(); goToHome(); });
        TextView menuStore = findViewById(R.id.menu_store);
        menuStore.setOnClickListener(v -> { closeMenu(); goToStores(); });
        TextView menuLogout = findViewById(R.id.menu_logout);
        menuLogout.setOnClickListener(v -> { closeMenu(); logout(); });

        // Bottom nav
        NavUtil.setActiveNav(this, R.id.nav_books);
        findViewById(R.id.nav_home).setOnClickListener(v -> goToHome());
        findViewById(R.id.nav_books).setOnClickListener(v -> {});
        findViewById(R.id.nav_store).setOnClickListener(v -> goToStores());

        // Tabs
        tabNonfiction = findViewById(R.id.tab_nonfiction);
        tabFiction = findViewById(R.id.tab_fiction);
        tabNonfiction.setOnClickListener(v -> switchTab(false));
        tabFiction.setOnClickListener(v -> switchTab(true));

        // Search
        EditText etSearch = findViewById(R.id.et_search);
        etSearch.addTextChangedListener(new TextWatcher() {
            public void afterTextChanged(Editable s) {
                searchQuery = s.toString().toLowerCase();
                filterAndDisplay();
            }
            public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            public void onTextChanged(CharSequence s, int st, int b, int c) {}
        });

        // RecyclerView
        RecyclerView rvBooks = findViewById(R.id.rv_books);
        rvBooks.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new BookAdapter(this, filteredBooks, this::openBookDetail);
        rvBooks.setAdapter(adapter);

        filterAndDisplay();

        root.setOnClickListener(v -> closeMenu());
    }

    private void switchTab(boolean fiction) {
        showingFiction = fiction;
        if (fiction) {
            tabFiction.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_active));
            tabFiction.setTextColor(0xFFFFFFFF);
            tabFiction.setTypeface(null, android.graphics.Typeface.BOLD);
            tabNonfiction.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_inactive));
            tabNonfiction.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
            tabNonfiction.setTypeface(null, android.graphics.Typeface.NORMAL);
        } else {
            tabNonfiction.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_active));
            tabNonfiction.setTextColor(0xFFFFFFFF);
            tabNonfiction.setTypeface(null, android.graphics.Typeface.BOLD);
            tabFiction.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_tab_inactive));
            tabFiction.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
            tabFiction.setTypeface(null, android.graphics.Typeface.NORMAL);
        }
        filterAndDisplay();
    }

    private void filterAndDisplay() {
        List<BookModel> source = showingFiction ? allFiction : allNonFiction;
        filteredBooks = new ArrayList<>();
        for (BookModel book : source) {
            if (searchQuery.isEmpty()
                    || book.title.toLowerCase().contains(searchQuery)
                    || book.author.toLowerCase().contains(searchQuery)) {
                filteredBooks.add(book);
            }
        }
        adapter.updateBooks(filteredBooks);
    }

    private void openBookDetail(BookModel book) {
        Intent intent = new Intent(this, BookDetailActivity.class);
        intent.putExtra("title", book.title);
        intent.putExtra("author", book.author);
        intent.putExtra("genre", book.genre);
        intent.putExtra("synopsis", book.synopsis);
        intent.putExtra("coverFile", book.coverFile);
        startActivity(intent);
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

    private void goToStores() {
        startActivity(new Intent(this, StoresActivity.class));
    }

    private void logout() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}
