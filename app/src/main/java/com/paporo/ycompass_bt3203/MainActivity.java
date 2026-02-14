package com.paporo.ycompass_bt3203;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
     Button btnCompute, btnClear;
     EditText ePrelim, eMidterm, ePrefinal, eFinals;
     TextView fiGrade;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnCompute = findViewById(R.id.btnCompute);
        btnClear = findViewById(R.id.btnClear);
        ePrelim = findViewById(R.id.ePrelim);
        eMidterm = findViewById(R.id.eMidterm);
        ePrefinal = findViewById(R.id.ePrefinal);
        eFinals = findViewById(R.id.eFinals);
        fiGrade = findViewById(R.id.fiGrade);

        btnCompute.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {


                if (ePrelim.getText().toString().isEmpty() ||
                        eMidterm.getText().toString().isEmpty() ||
                        ePrefinal.toString().isEmpty() ||
                        eFinals.getText().toString().isEmpty()) {
                    fiGrade.setText("Please enter all grades");
                    return;
                }

                double prelim = Double.parseDouble(ePrelim.getText().toString());
                double midterm = Double.parseDouble(eMidterm.getText().toString());
                double prefinal = Double.parseDouble(ePrefinal.getText().toString());
                double finals = Double.parseDouble(eFinals.getText().toString());

                double finalGrade =
                        (prelim * 0.20) +
                                (midterm * 0.20) +
                                (prefinal * 0.20) +
                                (finals * 0.40);

                fiGrade.setText("Final Grade: " + String.format("%.2f", finalGrade));
            }
        });
        btnClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ePrelim.setText("");
                eMidterm.setText("");
                ePrefinal.setText("");
                eFinals.setText("");
                fiGrade.setText("Final Grade:");
            }
        });
    }
}