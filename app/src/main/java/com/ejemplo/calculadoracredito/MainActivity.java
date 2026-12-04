package com.ejemplo.calculadoracredito;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText campoMonto;
    private EditText campoCuotas;
    private EditText campoInteres;

    private TextView etiValorCuota;
    private TextView etiValorTotal;
    private TextView etiGananciaTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        campoMonto = findViewById(R.id.campoMonto);
        campoCuotas = findViewById(R.id.campoCuotas);
        campoInteres = findViewById(R.id.campoInteres);

        etiValorCuota = findViewById(R.id.etiValorCuota);
        etiValorTotal = findViewById(R.id.etiValorTotal);
        etiGananciaTotal = findViewById(R.id.etiGananciaTotal);
    }

    public void calcularCredito(View view) {
        String strMonto = campoMonto.getText().toString().trim();
        String strCuotas = campoCuotas.getText().toString().trim();
        String strInteres = campoInteres.getText().toString().trim();

        if (strMonto.isEmpty() || strCuotas.isEmpty() || strInteres.isEmpty()) {
            Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        double monto;
        int cuotas;
        double interesMensualPct;

        try {
            monto = Double.parseDouble(strMonto);
            cuotas = Integer.parseInt(strCuotas);
            interesMensualPct = Double.parseDouble(strInteres);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Por favor ingrese valores numéricos válidos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (monto <= 0 || cuotas <= 0 || interesMensualPct < 0) {
            Toast.makeText(this, "El monto y las cuotas deben ser mayores a cero", Toast.LENGTH_SHORT).show();
            return;
        }

        double valorCuota;
        double tasaDecimal = interesMensualPct / 100.0;

        if (tasaDecimal > 0) {
            // Fórmula estándar de amortización de crédito (cuota fija)
            double factor = Math.pow(1 + tasaDecimal, cuotas);
            valorCuota = monto * (tasaDecimal * factor) / (factor - 1);
        } else {
            valorCuota = monto / cuotas;
        }

        double valorTotal = valorCuota * cuotas;
        double gananciaTotal = valorTotal - monto;

        // Formatear resultados como moneda
        etiValorCuota.setText(String.format(Locale.getDefault(), "$ %,.2f", valorCuota));
        etiValorTotal.setText(String.format(Locale.getDefault(), "$ %,.2f", valorTotal));
        etiGananciaTotal.setText(String.format(Locale.getDefault(), "$ %,.2f", gananciaTotal));
    }
}
