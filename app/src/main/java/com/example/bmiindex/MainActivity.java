package com.example.bmiindex;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    EditText edWeight,edFeet,edInch;
    Button buttonCal;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edWeight = findViewById(R.id.edWeight);
        edFeet = findViewById(R.id.edFeet);
        edInch = findViewById(R.id.edInch);
        buttonCal = findViewById(R.id.buttonCal);
        tvResult = findViewById(R.id.tvResult);



       buttonCal.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View view) {

                if (edInch.length()>0 && edFeet.length()>0 && edWeight.length()>0){

               String sWeight = edWeight.getText().toString();
               String sFeet = edFeet.getText().toString();
               String sInh = edInch.getText().toString();






                   float Weight = Float.parseFloat(sWeight);
                   float Feet = Float.parseFloat(sFeet);
                   float Inch = Float.parseFloat(sInh);



                   float height = (float) (Feet*0.3048);
                   float  height2 = (float) (Inch*0.0254);
                   float height3 = height+height2;
                   float bmi = Weight/(height3*height3);


                   if ( bmi > 18 && bmi <24 ){
                       tvResult.setText("YOUR BMI INDEX IS "+bmi+ "\n YOU ARE A PERFECT" );

                   } else if ( bmi > 24 ) {
                       tvResult.setText("YOUR BMI INDEX IS "+bmi+ "\n YOU ARE A OVER WEIGHT" );

                   }else {
                       edWeight.setError("PLEASE INPUT A NUMBER");
                       tvResult.setText("YOUR BMI INDEX IS "+bmi+ "\n YOU ARE A UNDER WEIGHT" );

                   }



               }









           }
       });












    }
}