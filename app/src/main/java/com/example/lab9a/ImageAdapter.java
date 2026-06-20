package com.example.lab9a;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class ImageAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Uri> imageUris;

    public ImageAdapter(Context context,
                        ArrayList<Uri> imageUris) {

        this.context = context;
        this.imageUris = imageUris;
    }

    @Override
    public int getCount() {
        return imageUris.size();
    }

    @Override
    public Object getItem(int position) {
        return imageUris.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position,
                        View convertView,
                        ViewGroup parent) {

        ImageView imageView;

        if (convertView == null) {

            imageView = new ImageView(context);

            imageView.setLayoutParams(
                    new ViewGroup.LayoutParams(
                            350,
                            350));

            imageView.setScaleType(
                    ImageView.ScaleType.CENTER_CROP);

        } else {

            imageView = (ImageView) convertView;
        }

        Glide.with(context)
                .load(imageUris.get(position))
                .centerCrop()
                .into(imageView);

        return imageView;
    }
}