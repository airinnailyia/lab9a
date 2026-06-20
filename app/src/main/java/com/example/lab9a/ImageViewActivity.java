package com.example.lab9a;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;


import androidx.appcompat.app.AppCompatActivity;

public class ImageViewActivity extends AppCompatActivity {

    private ImageView fullImageView;
    private Button deleteButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_image_view);

        fullImageView = findViewById(R.id.fullImageView);
        deleteButton = findViewById(R.id.deleteButton);

        String imageUri =
                getIntent().getStringExtra("image_uri");

        if (imageUri != null) {

            fullImageView.setImageURI(
                    Uri.parse(imageUri));
        }

        deleteButton.setOnClickListener(v -> {

            new AlertDialog.Builder(this)
                    .setTitle("Delete Image")
                    .setMessage("Are you sure you want to delete this image?")
                    .setPositiveButton("Yes", (dialog, which) -> {

                        getContentResolver().delete(
                                Uri.parse(imageUri),
                                null,
                                null
                        );

                        Toast.makeText(
                                this,
                                "Image deleted",
                                Toast.LENGTH_SHORT
                        ).show();

                        finish();

                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }
}