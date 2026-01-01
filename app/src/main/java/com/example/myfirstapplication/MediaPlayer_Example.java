package com.example.myfirstapplication;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

public class MediaPlayer_Example extends AppCompatActivity implements View.OnClickListener {
    Button btnplay,btnpause,btnstop;
    MediaPlayer mp;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mediaplyer_example);

        mp = new MediaPlayer();

        try {
            mp.setDataSource(Environment.getExternalStorageDirectory().getAbsolutePath()+"/x1.mp3");
            mp.prepare();
        } catch (IOException e) {
            e.printStackTrace();
        }

        btnplay = (Button) findViewById(R.id.button_play);
        btnpause= (Button) findViewById(R.id.button_pause);
        btnstop = (Button) findViewById(R.id.button_stop);

        btnplay.setOnClickListener(this);
        btnpause.setOnClickListener(this);
        btnstop.setOnClickListener(this);

    }

    @Override
    public void onClick(View view) {
        if(view == btnplay)
        {
           mp.start();
        }

        if(view == btnpause)
        {
           mp.pause();
        }

        if(view == btnstop)
        {
           mp.stop();
           mp.prepareAsync();
           mp.seekTo(0);
        }
    }
}
