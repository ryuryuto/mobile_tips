package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private RadioButton maleRadioButton;
    private RadioButton femaleRadioButton;
    private EditText ageEditText;
    private EditText heightEditText;
    private EditText weightEditText;
    private TextView resultTextView;
    private Button calculateButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //Toast.makeText(this, "要显示的文本", Toast.LENGTH_LONG).show();

        findViews();
        setupButtonClickListener();
    }

    private void findViews(){
        maleRadioButton = findViewById(R.id.radio_button_male);
        femaleRadioButton = findViewById(R.id.radio_button_female);
        ageEditText = findViewById(R.id.edit_text_age);
        heightEditText = findViewById(R.id.edit_text_height);
        weightEditText = findViewById(R.id.edit_text_weight);
        resultTextView = findViewById(R.id.text_view_result);
        calculateButton = findViewById(R.id.button_calculate);
    }

    private void setupButtonClickListener(){
        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ageText = ageEditText.getText().toString();
                int age = Integer.parseInt(ageText);
                double bmi = calculateBmi();
                if(age < 18){
                    displayGuidance(bmi);
                }
                else {
                    displayBmi(bmi);
                }
            }
        });
    }

    private double calculateBmi(){
        String heightText = heightEditText.getText().toString();
        String weightText = weightEditText.getText().toString();
        double height = Double.parseDouble(heightText) / 100;
        double weight = Double.parseDouble(weightText);
        double bmi = weight / (height * height);

        return bmi;
    }

    private void displayBmi(double bmi){
        DecimalFormat decimalFormatter = new DecimalFormat("0.00");

//        String resultText = String.format("%.0f", bmi);
        String resultText = decimalFormatter.format(bmi);

        if (bmi < 18.5){
            resultText += " - 你的体重过低！";
        } else if (bmi < 24) {
            resultText += " - 你的体重正常";
        } else if (bmi < 28) {
            resultText += " - 你超重了！";
        }
        else {
            resultText += " - 你属于肥胖，有健康风险！";
        }

        resultTextView.setText("你的体重指数是：" + resultText);
    }

    private void displayGuidance(double bmi){
        String resultText = String.format("%.2f", bmi);
        if (maleRadioButton.isChecked()){
            resultText += " - 由于不满18岁，关于男孩体重指数范围请咨询医生";
        } else if (femaleRadioButton.isChecked()) {
            resultText += " - 由于不满18岁，关于女孩体重指数范围请咨询医生";
        }
        else {
            resultText += " - 由于不满18岁，关于体重健康范围请咨询医生";
        }
        resultTextView.setText(resultText);
    }

}