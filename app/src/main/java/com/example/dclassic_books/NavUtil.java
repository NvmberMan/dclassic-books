package com.example.dclassic_books;

import android.app.Activity;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;

public class NavUtil {

    private static final int[][] NAV_ITEMS = {
        {R.id.nav_home,  R.id.nav_home_icon,  R.id.nav_home_label},
        {R.id.nav_books, R.id.nav_books_icon, R.id.nav_books_label},
        {R.id.nav_store, R.id.nav_store_icon, R.id.nav_store_label}
    };

    public static void setActiveNav(Activity activity, int activeNavId) {
        for (int[] item : NAV_ITEMS) {
            ImageView icon  = activity.findViewById(item[1]);
            TextView  label = activity.findViewById(item[2]);
            if (icon == null || label == null) continue;
            boolean active = (item[0] == activeNavId);
            int color = active
                ? ContextCompat.getColor(activity, R.color.primary)
                : ContextCompat.getColor(activity, R.color.white);
            icon.setColorFilter(color);
            label.setTextColor(color);
            label.setTypeface(null, active ? Typeface.BOLD : Typeface.NORMAL);
        }
    }
}
