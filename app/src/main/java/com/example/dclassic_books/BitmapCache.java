package com.example.dclassic_books;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class BitmapCache {

    private static final Map<String, Bitmap> cache = new HashMap<>();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());

    public static void load(Context context, String assetPath, Consumer<Bitmap> callback) {
        if (assetPath == null) {
            callback.accept(null);
            return;
        }
        Bitmap cached = cache.get(assetPath);
        if (cached != null) {
            callback.accept(cached);
            return;
        }
        new Thread(() -> {
            try {
                InputStream is = context.getApplicationContext().getAssets().open(assetPath);
                Bitmap bitmap = BitmapFactory.decodeStream(is);
                is.close();
                if (bitmap != null) cache.put(assetPath, bitmap);
                mainHandler.post(() -> callback.accept(bitmap));
            } catch (Exception e) {
                mainHandler.post(() -> callback.accept(null));
            }
        }).start();
    }
}
