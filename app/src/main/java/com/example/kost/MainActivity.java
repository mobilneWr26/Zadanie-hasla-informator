package com.example.kost;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText emailEditText, hasloEditText, powtorzHasloEditText;
    Button buttonZatwierdz;
    TextView textViewWiadomosc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        emailEditText = findViewById(R.id.emailEditText);
        hasloEditText = findViewById(R.id.hasloEditText);
        powtorzHasloEditText = findViewById(R.id.powtorzHasloEditText);
        buttonZatwierdz = findViewById(R.id.buttonZatwierdz);
        textViewWiadomosc = findViewById(R.id.textViewWiadomosc);

        textViewWiadomosc.setText("Autor: 111111111");

        buttonZatwierdz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String email = emailEditText.getText().toString().trim();
                String haslo = hasloEditText.getText().toString();
                String powtorzoneHaslo = powtorzHasloEditText.getText().toString();

                if (!email.contains("@")) {
                    textViewWiadomosc.setText("Nieprawidłowy adres e-mail");
                } else if (!haslo.equals(powtorzoneHaslo)) {
                    textViewWiadomosc.setText("Hasła się różnią");
                }
                else {
                    textViewWiadomosc.setText("Witaj "+ email);
                }

            }
        });
    }
}