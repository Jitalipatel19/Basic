package com.example.myfirstapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.ToggleButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Actv_Example extends AppCompatActivity {
    AutoCompleteTextView actv1;

    String[] lang={"C","CPP","JAVA","PYTHON","ANDROID","PHP","ASP.NET"};
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.actv_example);

        actv1 = (AutoCompleteTextView) findViewById(R.id.actv1);

        ArrayAdapter aa= new ArrayAdapter(this, android.R.layout.select_dialog_item,lang);
        actv1.setThreshold(1);
        actv1.setAdapter(aa);
        actv1.setTextColor(Color.RED);


    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        Intent i;
        switch (item.getItemId())
        {
            case R.id.actv_example:
                i=new Intent(getApplicationContext(),Actv_Example.class);
                startActivity(i);
                return true;
            case R.id.alert_example:
                i=new Intent(getApplicationContext(),Alert_Example.class);
                startActivity(i);
                return true;
            case R.id.analog_digital:
                i=new Intent(getApplicationContext(),Analog_Digital_Example.class);
                startActivity(i);
                return true;
            case R.id.checkbox_example:
                i=new Intent(getApplicationContext(),Checkbox_Example.class);
                startActivity(i);
                return true;
            case R.id.custom_toast:
                i=new Intent(getApplicationContext(),Custom_Toast_Example.class);
                startActivity(i);
                return true;
            case R.id.dpicker:
                i=new Intent(getApplicationContext(),DatePicker_Example.class);
                startActivity(i);
                return true;
            case R.id.first_activity:
                i=new Intent(getApplicationContext(),First_Activity.class);
                startActivity(i);
                return true;
            case R.id.if_example:
                i=new Intent(getApplicationContext(),If_Example.class);
                startActivity(i);
                return true;
            case R.id.implicit_intent_example:
                i=new Intent(getApplicationContext(),Implicit_Itent_Example.class);
                startActivity(i);
                return true;
            case R.id.mainactivity:
                i=new Intent(getApplicationContext(),MainActivity.class);
                startActivity(i);
                return true;
            case R.id.one_activity:
                i=new Intent(getApplicationContext(),One_Activity.class);
                startActivity(i);
                return true;
            case R.id.rbar_example:
                i=new Intent(getApplicationContext(),Ratingbar_Example.class);
                startActivity(i);
                return true;
            case R.id.pbar_example:
                i=new Intent(getApplicationContext(),ProgressBar_Example.class);
                startActivity(i);
                return true;
            case R.id.screen_orientation_example:
                i=new Intent(getApplicationContext(),Screen_Oreintation_Exaample.class);
                startActivity(i);
                return true;
            case R.id.seekbar_example:
                i=new Intent(getApplicationContext(),Seekbar_Example.class);
                startActivity(i);
                return true;
            case R.id.spinner:
                i=new Intent(getApplicationContext(),Spinner_Example.class);
                startActivity(i);
                return true;
            case R.id.tpicker:
                i=new Intent(getApplicationContext(),TimePicker_Example.class);
                startActivity(i);
                return true;
            case R.id.toggle_button:
                i=new Intent(getApplicationContext(), ToggleButton.class);
                startActivity(i);
                return true;
            case R.id.while_example:
                i=new Intent(getApplicationContext(),While_Example.class);
                startActivity(i);
                return true;
            case R.id.switch_example:
                i=new Intent(getApplicationContext(),Switch_Example.class);
                startActivity(i);
                return true;
            default:
                return super.onOptionsItemSelected(item);





        }


    }
}
