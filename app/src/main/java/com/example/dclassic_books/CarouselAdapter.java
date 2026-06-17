package com.example.dclassic_books;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class CarouselAdapter extends RecyclerView.Adapter<CarouselAdapter.ViewHolder> {

    static final int[] IMAGES = {
        R.drawable.store_menteng,
        R.drawable.store_sudirman,
        R.drawable.store_bandung,
        R.drawable.store_surabaya
    };

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ImageView img = new ImageView(parent.getContext());
        img.setLayoutParams(new ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        ));
        img.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return new ViewHolder(img);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ((ImageView) holder.itemView).setImageResource(IMAGES[position]);
    }

    @Override
    public int getItemCount() {
        return IMAGES.length;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ViewHolder(ImageView view) { super(view); }
    }
}
