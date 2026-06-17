package com.example.dclassic_books;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {

    private static BookData cachedData = null;

    public static BookData getBooks(Context context) {
        if (cachedData != null) return cachedData;
        try {
            InputStream is = context.getAssets().open("books_data.json");
            byte[] buffer = new byte[is.available()];
            is.read(buffer);
            is.close();
            JSONObject root = new JSONObject(new String(buffer, StandardCharsets.UTF_8));
            cachedData = new BookData(
                parseBooks(root.getJSONArray("featured")),
                parseBooks(root.getJSONArray("fiction")),
                parseBooks(root.getJSONArray("nonFiction"))
            );
            return cachedData;
        } catch (Exception e) {
            return new BookData(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
        }
    }

    private static List<BookModel> parseBooks(JSONArray array) throws Exception {
        List<BookModel> result = new ArrayList<>();
        for (int i = 0; i < array.length(); i++) {
            JSONObject obj = array.getJSONObject(i);
            String category = obj.getString("category");
            boolean isFiction = category.equals("fiction");
            result.add(new BookModel(
                obj.getString("title"),
                obj.getString("author"),
                isFiction ? "Fiction" : "Non-Fiction",
                obj.getString("description"),
                obj.getString("coverFile"),
                isFiction,
                obj.getInt("year")
            ));
        }
        return result;
    }

    public static class BookData {
        public final List<BookModel> featured;
        public final List<BookModel> fiction;
        public final List<BookModel> nonFiction;

        BookData(List<BookModel> featured, List<BookModel> fiction, List<BookModel> nonFiction) {
            this.featured = featured;
            this.fiction = fiction;
            this.nonFiction = nonFiction;
        }
    }
}
