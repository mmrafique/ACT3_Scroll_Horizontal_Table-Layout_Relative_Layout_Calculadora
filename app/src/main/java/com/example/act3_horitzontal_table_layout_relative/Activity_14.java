package com.example.act3_horitzontal_table_layout_relative;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Activity_14 extends AppCompatActivity {

    private TextView tvPantalla;
    private String numActual = "";
    private String numAnterior = "";
    private String operador = "";
    private boolean novaOperacio = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_14);

        tvPantalla = findViewById(R.id.tvPantalla);

        // Botons de numeros
        int[] botonsNumeros = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        for (int id : botonsNumeros) {
            Button btn = findViewById(id);
            btn.setOnClickListener(v -> {
                if (novaOperacio) {
                    numActual = "";
                    novaOperacio = false;
                }
                numActual += ((Button) v).getText().toString();
                tvPantalla.setText(numActual);
            });
        }

        // Boto del punt decimal
        Button btnPunt = findViewById(R.id.btnPunt);
        btnPunt.setOnClickListener(v -> {
            if (!numActual.contains(".")) {
                if (numActual.isEmpty()) {
                    numActual = "0";
                }
                numActual += ".";
                tvPantalla.setText(numActual);
            }
        });

        // Botons d'operadors
        Button btnSumar = findViewById(R.id.btnSumar);
        Button btnRestar = findViewById(R.id.btnRestar);
        Button btnMultiplicar = findViewById(R.id.btnMultiplicar);
        Button btnDividir = findViewById(R.id.btnDividir);

        btnSumar.setOnClickListener(v -> seleccionarOperador("+"));
        btnRestar.setOnClickListener(v -> seleccionarOperador("-"));
        btnMultiplicar.setOnClickListener(v -> seleccionarOperador("x"));
        btnDividir.setOnClickListener(v -> seleccionarOperador("/"));

        // Boto igual
        Button btnIgual = findViewById(R.id.btnIgual);
        btnIgual.setOnClickListener(v -> calcularResultat());

        // Boto C (netejar)
        Button btnC = findViewById(R.id.btnC);
        btnC.setOnClickListener(v -> {
            numActual = "";
            numAnterior = "";
            operador = "";
            novaOperacio = false;
            tvPantalla.setText("0");
        });

        // Boto esborrar (backspace)
        Button btnBorrar = findViewById(R.id.btnBorrar);
        btnBorrar.setOnClickListener(v -> {
            if (!numActual.isEmpty()) {
                numActual = numActual.substring(0, numActual.length() - 1);
                if (numActual.isEmpty()) {
                    tvPantalla.setText("0");
                } else {
                    tvPantalla.setText(numActual);
                }
            }
        });
    }

    private void seleccionarOperador(String op) {
        if (!numActual.isEmpty()) {
            if (!numAnterior.isEmpty() && !operador.isEmpty()) {
                calcularResultat();
            }
            numAnterior = numActual;
            numActual = "";
            operador = op;
        }
    }

    private void calcularResultat() {
        if (!numAnterior.isEmpty() && !numActual.isEmpty() && !operador.isEmpty()) {
            double num1 = Double.parseDouble(numAnterior);
            double num2 = Double.parseDouble(numActual);
            double resultat = 0;

            switch (operador) {
                case "+":
                    resultat = num1 + num2;
                    break;
                case "-":
                    resultat = num1 - num2;
                    break;
                case "x":
                    resultat = num1 * num2;
                    break;
                case "/":
                    if (num2 != 0) {
                        resultat = num1 / num2;
                    } else {
                        tvPantalla.setText("Error");
                        numActual = "";
                        numAnterior = "";
                        operador = "";
                        return;
                    }
                    break;
            }

            // Si el resultat es un numero enter, mostrar sense decimals
            if (resultat == (int) resultat) {
                numActual = String.valueOf((int) resultat);
            } else {
                numActual = String.valueOf(resultat);
            }

            tvPantalla.setText(numActual);
            numAnterior = "";
            operador = "";
            novaOperacio = true;
        }
    }
}
