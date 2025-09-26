package com.example.radioapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    RadioGroup radiecitos;
    RadioButton radioBotoncito, radioBotoncito2;
    Button seleccionado, eliminar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        radiecitos = findViewById(R.id.radiogrupo);
        radioBotoncito = findViewById(R.id.masculino);
        radioBotoncito2 = findViewById(R.id.femenino);

        radioBotoncito.setOnClickListener(this);
        radioBotoncito2.setOnClickListener(this);
        radiecitos.setOnClickListener(this);

        seleccionado = findViewById(R.id.desplegar);
        seleccionado.setOnClickListener(this);

        eliminar = findViewById(R.id.limpiar);
        eliminar.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        Clasesita objetito = new Clasesita();
        if (v instanceof RadioButton){
            if (radioBotoncito.isChecked()){
                Toast.makeText(this, objetito.regreso(), Toast.LENGTH_SHORT).show();

            }

            else
            if (radioBotoncito2.isChecked()){
                Toast.makeText(this, objetito.regreso2(), Toast.LENGTH_SHORT).show();
            }
        }
        else
        if(v instanceof Button){
            String cadenita = ((Button)v).getText().toString();
            if (cadenita.equals("desplegar"))
                if (radioBotoncito.isChecked())
                    Toast.makeText(this, objetito.regreso(), Toast.LENGTH_SHORT).show();

            else if (radioBotoncito2.isChecked())
                    Toast.makeText(this, objetito.regreso2(), Toast.LENGTH_SHORT).show();

            if (cadenita.equals("limpiar"))
                    radiecitos.clearCheck();
        }
    }
}