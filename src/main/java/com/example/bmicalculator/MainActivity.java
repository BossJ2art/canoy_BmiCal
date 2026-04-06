package com.example.bmicalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText weightInput, heightInput;
    Button calcButton;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        weightInput = findViewById(R.id.weightInput);
        heightInput = findViewById(R.id.heightInput);
        calcButton = findViewById(R.id.calcButton);
        resultText = findViewById(R.id.resultText);

        calcButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String weightStr = weightInput.getText().toString();
                String heightStr = heightInput.getText().toString();

                if (weightStr.isEmpty() || heightStr.isEmpty()) {
                    resultText.setText("Please enter all values");
                    return;
                }
                double weight = Double.parseDouble(weightStr);
                double heightCm = Double.parseDouble(heightStr);

                double bmi = BMICalculator.calculateBMI(weight, heightCm);
                String category = BMICalculator.getCategory(bmi);


                if (bmi < 18.5) {
                    category = "Underweight";
                } else if (bmi < 24.9) {
                    category = "Normal";
                } else if (bmi < 29.9) {
                    category = "Overweight";
                } else {
                    category = "Obese";
                }

                resultText.setText("BMI: " + String.format("%.2f", bmi) + "\n" + category);
            }
        });
    }
}