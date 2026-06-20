package com.example.lab9a;

import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.database.Cursor;
import android.widget.GridView;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class GalleryActivity extends AppCompatActivity {

    private GridView gridView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gallery);

        gridView = findViewById(R.id.gridView);

        ArrayList<Uri> imageUris = loadImages();

        ImageAdapter adapter =
                new ImageAdapter(this, imageUris);

        gridView.setAdapter(adapter);


        gridView.setOnItemClickListener((parent, view, position, id) -> {

            Intent intent =
                    new Intent(
                            GalleryActivity.this,
                            ImageViewActivity.class);

            intent.putExtra(
                    "image_uri",
                    imageUris.get(position).toString()
            );

            startActivity(intent);
        });

    }

    private ArrayList<Uri> loadImages() {

        ArrayList<Uri> imageUris = new ArrayList<>();

        String[] projection = {
                MediaStore.Images.Media._ID
        };

        Cursor cursor =
                getContentResolver().query(
                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                        projection,
                        null,
                        null,
                        MediaStore.Images.Media.DATE_ADDED + " DESC"
                );

        if (cursor != null) {

            while (cursor.moveToNext()) {

                long id = cursor.getLong(
                        cursor.getColumnIndexOrThrow(
                                MediaStore.Images.Media._ID));

                Uri uri =
                        Uri.withAppendedPath(
                                MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                                String.valueOf(id));

                imageUris.add(uri);
            }

            cursor.close();
        }

        return imageUris;
    }
}