package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    //TODO:
    //If firstNr and secondNr has value, operand != null -> calculate sum ?
    //firstNr = result, secondNr = null,
    //secondNr = input.getText() on calculate
    private Button
            btn_1, btn_2, btn_3, btn_4, btn_5, btn_6, btn_7,
            btn_8, btn_9, btn_0, btn_C, btn_Equals, btn_Plus,
            btn_Minus, btn_Multiplication, btn_Divide;

    private Integer firstNumber = null, secondNumber = null, result;
    private enum MathOperator{
        Add(" + "),
        Subtract(" - "),
        Multiply(" * "),
        Divide(" / "),
        Null("");

        private final String operand;

        MathOperator(String operand){
            this.operand = operand;
        }
    }
    private MathOperator currentOperation = MathOperator.Null;



    private TextView input;
    private TextView sum;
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

        Button[] buttons = {
            findViewById(R.id.btn_1),
            findViewById(R.id.btn_2),
            findViewById(R.id.btn_3),
            findViewById(R.id.btn_4),
            findViewById(R.id.btn_5),
            findViewById(R.id.btn_6),
            findViewById(R.id.btn_7),
            findViewById(R.id.btn_8),
            findViewById(R.id.btn_9),
            findViewById(R.id.btn_0),
            findViewById(R.id.btn_Clear),
            findViewById(R.id.btn_Result),
            findViewById(R.id.btn_Addition),
            findViewById(R.id.btn_Subtraction),
            findViewById(R.id.btn_Multiplication),
            findViewById(R.id.btn_Divide),
        };

        input = findViewById(R.id.textView);
        sum = findViewById(R.id.textView2);



        for(Button btn: buttons){
            btn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (v.getId() == R.id.btn_1) input.append("1");
                    if (v.getId() == R.id.btn_2) input.append("2");
                    if (v.getId() == R.id.btn_3) input.append("3");
                    if (v.getId() == R.id.btn_4) input.append("4");
                    if (v.getId() == R.id.btn_5) input.append("5");
                    if (v.getId() == R.id.btn_6) input.append("6");
                    if (v.getId() == R.id.btn_7) input.append("7");
                    if (v.getId() == R.id.btn_8) input.append("8");
                    if (v.getId() == R.id.btn_9) input.append("9");
                    if (v.getId() == R.id.btn_0) input.append("0");

                    if (v.getId() == R.id.btn_Clear){
                        firstNumber = null;
                        secondNumber = null;
                        input.setText("");
                        sum.setText("");
                    }

                    if (v.getId() == R.id.btn_Result) {
                        try {
                            secondNumber = Integer.parseInt(input.getText().toString());
                            switch (currentOperation) {
                                case Add:
                                    result = Math.addExact(firstNumber, secondNumber);
                                    sum.setText(String.valueOf(
                                            firstNumber +
                                                    currentOperation.operand +
                                                    secondNumber + " = " + result));
                                    firstNumber = null;
                                    secondNumber = null;
                                    input.setText("");
                                    break;
                                case Subtract:
                                    result = Math.subtractExact(firstNumber, secondNumber);
                                    sum.setText(String.valueOf(
                                            firstNumber +
                                                    currentOperation.operand +
                                                    secondNumber + " = " + result));
                                    firstNumber = null;
                                    secondNumber = null;
                                    break;
                                case Multiply:
                                    result = Math.multiplyExact(firstNumber, secondNumber);
                                    sum.setText(String.valueOf(
                                            firstNumber +
                                                    currentOperation.operand +
                                                    secondNumber + " = " + result));
                                    firstNumber = null;
                                    secondNumber = null;
                                    break;
                                case Divide:
                                    if (secondNumber == 0) {
                                        sum.setText("Error");
                                        Toast.makeText(
                                                MainActivity.this,
                                                "Can't divide by 0",
                                                Toast.LENGTH_SHORT).show();
                                        input.setText("");
                                    } else {
                                        result = Math.divideExact(firstNumber, secondNumber);
                                        sum.setText(String.valueOf(
                                                firstNumber +
                                                        currentOperation.operand +
                                                        secondNumber + "= " + result));
                                        firstNumber = null;
                                        secondNumber = null;
                                    }
                                    break;
                                case Null:
                                    Toast.makeText(
                                            MainActivity.this,
                                            "Error: Something went wrong",
                                            Toast.LENGTH_SHORT).show();
                                    break;
                                default:
                                    Toast.makeText(
                                            MainActivity.this,
                                            "Test: Default",
                                            Toast.LENGTH_SHORT).show();
                                    break;
                            }
                        }
                        catch (ArithmeticException e){
                            sum.setText("Overflow");

                            Toast.makeText(MainActivity.this,
                                    e.toString(),
                                    Toast.LENGTH_LONG).show();

                            currentOperation = MathOperator.Null;
                            input.setText("");
                            firstNumber = null;
                            secondNumber = null;
                        }catch(NumberFormatException e){
                            sum.setText("Overflow");

                            Toast.makeText(MainActivity.this,
                                    e.toString(),
                                    Toast.LENGTH_SHORT).show();

                            currentOperation = MathOperator.Null;
                            input.setText("");
                            firstNumber = null;
                            secondNumber = null;
                        }
                    };

                    try {
                        if (v.getId() == R.id.btn_Addition) {

                            if (input.getText().toString().isEmpty()) {
                                Toast.makeText(MainActivity.this,
                                        "Write a number",
                                        Toast.LENGTH_SHORT).show();
                                return;
                            }
                            if (firstNumber == null) {
                                firstNumber = Integer.parseInt(input.getText().toString());
                                currentOperation = MathOperator.Add;
                                input.setText("");
                            }
                        }

                        if (v.getId() == R.id.btn_Subtraction) {
                            if (input.getText().toString().isEmpty()) {
                                Toast.makeText(MainActivity.this,
                                        "Write a number",
                                        Toast.LENGTH_SHORT).show();
                                return;
                            }
                            if (firstNumber == null) {
                                firstNumber = Integer.parseInt(input.getText().toString());
                                currentOperation = MathOperator.Subtract;
                                input.setText("");
                            }
                        }

                        if (v.getId() == R.id.btn_Multiplication) {
                            if (input.getText().toString().isEmpty()) {
                                Toast.makeText(MainActivity.this,
                                        "Write a number",
                                        Toast.LENGTH_SHORT).show();
                                return;
                            }
                            if (firstNumber == null) {
                                firstNumber = Integer.parseInt(input.getText().toString());
                                currentOperation = MathOperator.Multiply;
                                input.setText("");
                            }
                        }

                        if (v.getId() == R.id.btn_Divide) {
                            if (input.getText().toString().isEmpty()) {
                                Toast.makeText(MainActivity.this,
                                        "Write a number",
                                        Toast.LENGTH_SHORT).show();
                                return;
                            }
                            if (firstNumber == null) {
                                firstNumber = Integer.parseInt(input.getText().toString());
                                currentOperation = MathOperator.Divide;
                                input.setText("");
                            }
                        }
                    }catch (NumberFormatException e){
                        sum.setText("Too many digits to handle");

                        Toast.makeText(
                                MainActivity.this,
                                e.toString(),
                                Toast.LENGTH_LONG).show();

                        currentOperation = MathOperator.Null;
                        input.setText("");
                        firstNumber = null;
                        secondNumber = null;
                    }catch (ArithmeticException e) {
                        sum.setText("Overflow");

                        Toast.makeText(MainActivity.this,
                                e.toString(),
                                Toast.LENGTH_LONG).show();

                        currentOperation = MathOperator.Null;
                        input.setText("");
                        firstNumber = null;
                        secondNumber = null;
                    }
                }
            });
        }
    }
}