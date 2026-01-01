package com.example.myfirstapplication;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class TextToSpeech_Example extends AppCompatActivity implements View.OnClickListener, TextToSpeech.OnInitListener {
    EditText edttext;
    Button btnspeech;

    TextToSpeech tts;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.texttospeech_example);

        tts = new TextToSpeech(this,this);

        edttext =(EditText) findViewById(R.id.editText_text);
        btnspeech = (Button) findViewById(R.id.button_speak);

        btnspeech.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if(view == btnspeech)
        {
            speakout();
        }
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
    private void speakout() {
        String text = edttext.getText().toString().trim();
        tts.speak(text,TextToSpeech.QUEUE_FLUSH,null);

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
