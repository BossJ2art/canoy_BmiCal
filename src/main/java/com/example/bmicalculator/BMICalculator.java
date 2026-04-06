package com.example.bmicalculator;

public class BMICalculator {

    public static double calculateBMI(double weight, double heightCm) {
        // convert cm → meters
        double heightM = heightCm / 100;
        return weight / (heightM * heightM);
    }

    public static String getCategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 24.9) {
            return "Normal";
        } else if (bmi < 29.9) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
}