package com.example.dclassic_books;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import androidx.viewpager2.widget.ViewPager2;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private int carouselIndex = 0;
    private ViewPager2 carouselPager;
    private View[] dots;
    private Handler carouselHandler;
    private Runnable carouselRunnable;
    private LinearLayout dropdownMenu;

    private static final int[] CARD_IDS   = {R.id.book_card_1, R.id.book_card_2, R.id.book_card_3, R.id.book_card_4};
    private static final int[] COVER_IDS  = {R.id.feat_cover_1, R.id.feat_cover_2, R.id.feat_cover_3, R.id.feat_cover_4};
    private static final int[] TITLE_IDS  = {R.id.feat_title_1, R.id.feat_title_2, R.id.feat_title_3, R.id.feat_title_4};
    private static final int[] AUTHOR_IDS = {R.id.feat_author_1, R.id.feat_author_2, R.id.feat_author_3, R.id.feat_author_4};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        setContentView(R.layout.activity_home);

        View root = findViewById(R.id.root_home);
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // Load username
        SharedPreferences prefs = getSharedPreferences("dc_prefs", MODE_PRIVATE);
        String username = prefs.getString("username", "Reader");
        TextView tvGreeting = findViewById(R.id.tv_greeting);
        tvGreeting.setText("Hello, " + username + "!");

        // Dropdown menu
        dropdownMenu = findViewById(R.id.dropdown_menu);
        View btnMenu = findViewById(R.id.btn_menu);
        btnMenu.setOnClickListener(v -> toggleMenu());

        TextView menuBooks = findViewById(R.id.menu_books);
        menuBooks.setOnClickListener(v -> { closeMenu(); goToBooks(); });
        TextView menuStore = findViewById(R.id.menu_store);
        menuStore.setOnClickListener(v -> { closeMenu(); goToStores(); });
        TextView menuLogout = findViewById(R.id.menu_logout);
        menuLogout.setOnClickListener(v -> { closeMenu(); logout(); });

        // Bottom nav
        NavUtil.setActiveNav(this, R.id.nav_home);
        findViewById(R.id.nav_home).setOnClickListener(v -> {});
        findViewById(R.id.nav_books).setOnClickListener(v -> goToBooks());
        findViewById(R.id.nav_store).setOnClickListener(v -> goToStores());

        // See all buttons
        findViewById(R.id.tv_see_all_books).setOnClickListener(v -> goToBooks());
        findViewById(R.id.tv_see_all_stores).setOnClickListener(v -> goToStores());

        // Featured books from JSON
        List<BookModel> featured = BookRepository.getBooks(this).featured;
        int count = Math.min(featured.size(), CARD_IDS.length);
        for (int i = 0; i < count; i++) {
            final BookModel book = featured.get(i);
            ((TextView) findViewById(TITLE_IDS[i])).setText(book.title);
            ((TextView) findViewById(AUTHOR_IDS[i])).setText(book.author);

            ImageView imgCover = findViewById(COVER_IDS[i]);
            BitmapCache.load(this, book.coverFile, bitmap -> {
                if (bitmap != null) imgCover.setImageBitmap(bitmap);
            });

            findViewById(CARD_IDS[i]).setOnClickListener(v -> openBookDetail(book));
        }

        // Carousel
        carouselPager = findViewById(R.id.carousel_pager);
        carouselPager.setAdapter(new CarouselAdapter());
        dots = new View[]{
            findViewById(R.id.dot_0),
            findViewById(R.id.dot_1),
            findViewById(R.id.dot_2),
            findViewById(R.id.dot_3)
        };

        carouselPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                carouselIndex = position;
                updateDots();
            }
        });

        findViewById(R.id.btn_carousel_prev).setOnClickListener(v -> {
            carouselIndex = (carouselIndex - 1 + 4) % 4;
            carouselPager.setCurrentItem(carouselIndex, true);
            resetCarouselTimer();
        });

        findViewById(R.id.btn_carousel_next).setOnClickListener(v -> {
            carouselIndex = (carouselIndex + 1) % 4;
            carouselPager.setCurrentItem(carouselIndex, true);
            resetCarouselTimer();
        });

        updateDots();
        startCarouselTimer();

        root.setOnClickListener(v -> closeMenu());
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

    private void updateDots() {
        for (int i = 0; i < dots.length; i++) {
            LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams) dots[i].getLayoutParams();
            if (i == carouselIndex) {
                lp.width = dpToPx(20);
                dots[i].setBackgroundColor(0xFFB83C3C);
            } else {
                lp.width = dpToPx(6);
                dots[i].setBackgroundColor(0x33B83C3C);
            }
            dots[i].setLayoutParams(lp);
        }
    }

    private void startCarouselTimer() {
        carouselHandler = new Handler(Looper.getMainLooper());
        carouselRunnable = () -> {
            carouselIndex = (carouselIndex + 1) % 4;
            carouselPager.setCurrentItem(carouselIndex, true);
            carouselHandler.postDelayed(carouselRunnable, 4000);
        };
        carouselHandler.postDelayed(carouselRunnable, 4000);
    }

    private void resetCarouselTimer() {
        carouselHandler.removeCallbacks(carouselRunnable);
        carouselHandler.postDelayed(carouselRunnable, 4000);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (carouselHandler != null) carouselHandler.removeCallbacks(carouselRunnable);
    }

    private void toggleMenu() {
        if (dropdownMenu.getVisibility() == View.VISIBLE) closeMenu();
        else dropdownMenu.setVisibility(View.VISIBLE);
    }

    private void closeMenu() {
        dropdownMenu.setVisibility(View.GONE);
    }

    private void goToBooks() {
        startActivity(new Intent(this, BooksActivity.class));
    }

    private void goToStores() {
        startActivity(new Intent(this, StoresActivity.class));
    }

    private void logout() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }

    private int dpToPx(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}
