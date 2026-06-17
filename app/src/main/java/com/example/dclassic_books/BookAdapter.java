package com.example.dclassic_books;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.ViewHolder> {

    public interface OnBookClickListener {
        void onBookClick(BookModel book);
    }

    private final Context context;
    private List<BookModel> books;
    private final OnBookClickListener listener;

    public BookAdapter(Context context, List<BookModel> books, OnBookClickListener listener) {
        this.context = context;
        this.books = books;
        this.listener = listener;
    }

    public void updateBooks(List<BookModel> newBooks) {
        this.books = newBooks;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_book_grid, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BookModel book = books.get(position);
        holder.tvTitle.setText(book.title);
        holder.tvAuthor.setText(book.author);
        holder.itemView.setOnClickListener(v -> listener.onBookClick(book));

        holder.imgCover.setImageBitmap(null);
        holder.imgCover.setTag(book.coverFile);
        BitmapCache.load(context, book.coverFile, bitmap -> {
            if (book.coverFile.equals(holder.imgCover.getTag())) {
                holder.imgCover.setImageBitmap(bitmap);
            }
        });
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView imgCover;
        final TextView tvTitle;
        final TextView tvAuthor;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCover = itemView.findViewById(R.id.img_cover);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvAuthor = itemView.findViewById(R.id.tv_author);
        }
    }
}
