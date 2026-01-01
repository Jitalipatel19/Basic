package com.example.myfirstapplication;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Camera_Example extends AppCompatActivity implements View.OnClickListener {
   Button btntake;
   ImageView i2;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.camera_example);

        btntake = (Button) findViewById(R.id.button_take);
        i2 = (ImageView) findViewById(R.id.imageView2);

        btntake.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if(view == btntake){
            Intent i =  new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(i,1250);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 1250){
            try {
                Bitmap bmp = (Bitmap) data.getExtras().get("data");
                i2.setImageBitmap(bmp);

            }catch (NullPointerException ex){
                Toast.makeText(getApplicationContext(), "Please Take a photo", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
