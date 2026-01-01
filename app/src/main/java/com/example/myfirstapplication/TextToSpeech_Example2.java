package com.example.myfirstapplication;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TextToSpeech_Example2 extends AppCompatActivity implements View.OnClickListener, TextToSpeech.OnInitListener, AdapterView.OnItemSelectedListener {

   EditText edtpitch,edttext;
   Spinner spinnspeed;
   Button btnspeak;
   String speed="";
   TextToSpeech tts;
    @Override
    protected void onPostCreate(@Nullable Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setContentView(R.layout.texttospeech_example2);

        tts = new TextToSpeech(this,this);

        edtpitch = (EditText) findViewById(R.id.editText_pitch);
        edttext = (EditText) findViewById(R.id.editText_Text);

        spinnspeed = (Spinner) findViewById(R.id.spinner_speed);

        loadspinnerspeed();

        btnspeak = (Button) findViewById(R.id.button_speak);

        btnspeak.setOnClickListener(this);
        spinnspeed.setOnItemSelectedListener(this);

    }

    private void loadspinnerspeed() {
        List labels = new ArrayList();
        labels.add("Very Slow");
        labels.add("Slow");
        labels.add("Very Fast");
        labels.add("Fast");
        labels.add("Very Fast");

        ArrayAdapter aa = new ArrayAdapter(this, android.R.layout.simple_spinner_item,labels);
        aa.setDropDownViewResource(android.R.layout.simple_spinner_item);
        spinnspeed.setAdapter(aa);
    }

    @Override
    public void onClick(View view) {
        if(view == btnspeak)
        {
                setSpeed();
                speakout();

        }
    }

    private void speakout() {
        String text = edttext.getText().toString().trim();
        tts.speak(text,TextToSpeech.QUEUE_FLUSH,null);

    }

    private void setSpeed() {
        if(speed.equals("Very Slow"))
        {
            tts.setSpeechRate(0.1f);
        }else if(speed.equals("Slow"))
        {
            tts.setSpeechRate(0.5f);
        }else if(speed.equals("Normal"))
        {
            tts.setSpeechRate(1.0f);
        }else if(speed.equals("Fast"))
        {
            tts.setSpeechRate(1.5f);
        }else if(speed.equals("Very Fast"))
        {
            tts.setSpeechRate(2.0f);
        }else
        {
            tts.setSpeechRate(1.0f);
        }
        float pitch = Float.parseFloat(edtpitch.getText().toString().trim());
        tts.setPitch(pitch);
    }

    @Override
    public void onInit(int i) {
        if(i==TextToSpeech.SUCCESS)
        {
            int result = tts.setLanguage(Locale.US);
            if(result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED)
            {
                Toast.makeText(getApplicationContext(), "Language Not Supported", Toast.LENGTH_SHORT).show();
            }else {
                speakout();

            }
        }else{
            Toast.makeText(getApplicationContext(), "Initialization Failed", Toast.LENGTH_SHORT).show();
        }
    }



    @Override
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
        speed = adapterView.getItemAtPosition(i).toString();
        Toast.makeText(getApplicationContext(), "Speed ="+speed, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onNothingSelected(AdapterView<?> adapterView) {

    }

    @Override
    protected void onDestroy() {
        if(tts!=null){
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}
