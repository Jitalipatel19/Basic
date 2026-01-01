package com.example.myfirstapplication;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

public class Media_Record_Example extends AppCompatActivity implements View.OnClickListener {
    Button btnstart,btnstop;
    String audiofilepath;
    MediaRecorder recorder;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.media_record_example);

        btnstart = (Button) findViewById(R.id.button_start_rec);
        btnstop = (Button) findViewById(R.id.button_stop_rec);

        btnstart.setOnClickListener(this);
        btnstop.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if(view == btnstart)
        {
            btnstop.setEnabled(true);
            btnstart.setEnabled(false);

            audiofilepath = Environment.getExternalStorageDirectory().getAbsolutePath()+"/audio.3gp";

            try {
                recorder = new MediaRecorder();
                recorder.setAudioSource(MediaRecorder.AudioSource.MIC);
                recorder.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
                recorder.setOutputFile(audiofilepath);
                recorder.setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB);
                recorder.prepare();
            } catch (IOException e) {
                e.printStackTrace();
            }
            recorder.start();

        }

        if(view == btnstop)
        {
            btnstart.setEnabled(true);
            btnstop.setEnabled(false);
            recorder.stop();
            recorder.release();
            recorder = null;

            addRecordingToMediaLibrary();


        }

    }

    private void addRecordingToMediaLibrary() {
        ContentValues cv = new ContentValues(4);
        cv.put(MediaStore.Audio.Media.TITLE,"audio"+"audio.3gp");
        long cureentMillisecond = System.currentTimeMillis();

        cv.put(MediaStore.Audio.Media.DATE_ADDED,(int)(cureentMillisecond/1000));
        cv.put(MediaStore.Audio.Media.MIME_TYPE,"audio/3gpp");
        cv.put(MediaStore.Audio.Media.DATA,audiofilepath);

        ContentResolver cr = getContentResolver();


        Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        Uri newuri = cr.insert(uri,cv);

        sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE,newuri));
        Toast.makeText(getApplicationContext(), "Audio File:"+newuri, Toast.LENGTH_SHORT).show();

    }
}
