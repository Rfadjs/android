package com.example.actividad24_09;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AResultado extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aresultado);

        EditText ETNombreFoto = findViewById(R.id.ETNombreFoto);
        Button btnGuardar = findViewById(R.id.btnGuardar);
        TextView resultado = findViewById(R.id.textResultado);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nombre = ETNombreFoto.getText().toString().trim();
                resultado.setText("Imagen guardada: " + nombre);
            }
        });
    }
}
