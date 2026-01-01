package com.example.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ToggleButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class For_Example extends AppCompatActivity implements View.OnClickListener {
    EditText edtno1;
    Button btnprintitech,btnprn1ton,btnoddno,btnevenno,btnsum,btnfact,btnmulti;
    TextView txtres;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.for_example);

        edtno1=(EditText) findViewById(R.id.edt_no1);

        btnprintitech=(Button) findViewById(R.id.button_iteh);
        btnprn1ton=(Button) findViewById(R.id.button_print1ton);
        btnoddno=(Button) findViewById(R.id.button_oddno);
        btnevenno=(Button) findViewById(R.id.button_evenno);
        btnsum=(Button) findViewById(R.id.button_sum);
        btnfact=(Button) findViewById(R.id.button_fact);
        btnmulti=(Button) findViewById(R.id.button_multi);

        txtres=(TextView) findViewById(R.id.txtres);

        btnprintitech.setOnClickListener(this);
        btnprn1ton.setOnClickListener(this);
        btnoddno.setOnClickListener(this);
        btnevenno.setOnClickListener(this);
        btnsum.setOnClickListener(this);
        btnfact.setOnClickListener(this);
        btnmulti.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
       int n=Integer.parseInt(edtno1.getText().toString().trim());
       txtres.setText("");
       if(view == btnprintitech ){
           for(int i=1; i<=n; i++)
           {
               txtres.append("Itech Computer Classes\n");
           }
       }

       if(view==btnprn1ton){
           n = Integer.parseInt(edtno1.getText().toString().trim());
           txtres.setText("");

               for(int i=1; i<=n; i++)
               {
                   txtres.append(i+"\n");
               }

       }

       if(view==btnoddno){
           n=Integer.parseInt(edtno1.getText().toString().trim());
           txtres.setText("");
           int i;
           for(i=1; i<=n;i+=2)
           {
               txtres.append(i+"\n");
           }
       }


        if(view==btnevenno){
            n=Integer.parseInt(edtno1.getText().toString().trim());
            txtres.setText("");
            int i;
            for(i=2; i<=n;i+=2)
            {
                txtres.append(i+"\n");
            }
        }

        if(view==btnsum){
            n=Integer.parseInt(edtno1.getText().toString().trim());
            int i,s=0;
            txtres.setText("");
            for(i=1;i<=n;i++)
            {
                txtres.append(i+"\n");
                s=s+i;
            }
            txtres.append("SUM="+s);
        }

        if(view==btnfact){
            n=Integer.parseInt(edtno1.getText().toString().trim());
            int i,f=1;
            for(i=1;i<=n;i++)
            {
                f=f*i;
            }
            txtres.setText("FACTORIAL OF "+n+" is " +f);
        }
        if(view==btnmulti){
            n=Integer.parseInt(edtno1.getText().toString().trim());
            int i;
            txtres.setText("");
            for(i=1;i<=10;i++){
                txtres.append(n+" * "+i+" = "+n*i+"\n");
            }
        }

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
