package com.example.myfirstapplication;

import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class VideoView_Example extends AppCompatActivity {
    VideoView vv;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.videoview_example);

        vv = (VideoView) findViewById(R.id.videoView1);

        MediaController mc = new MediaController(this);
        mc.setAnchorView(vv);

        Uri uri = Uri.parse(Environment.getExternalStorageDirectory().getAbsolutePath()+"/x1.mp4");
        vv.setMediaController(mc);
        vv.setVideoURI(uri);
        vv.requestFocus();
        vv.start();
    }
}
