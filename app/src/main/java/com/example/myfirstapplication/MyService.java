package com.example.myfirstapplication;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class MyService extends Service {
    MediaPlayer mp;
    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Toast.makeText(getApplicationContext(), "Service Started...", Toast.LENGTH_SHORT).show();
        mp = new MediaPlayer();
        mp = MediaPlayer.create(this,R.raw.a1);
        mp.start();
        return super.onStartCommand(intent, flags, startId);
    }

    @Override
    public void onDestroy() {
        Toast.makeText(getApplicationContext(), "Service Sttopped", Toast.LENGTH_SHORT).show();
        super.onDestroy();
        mp.stop();
    }
}
