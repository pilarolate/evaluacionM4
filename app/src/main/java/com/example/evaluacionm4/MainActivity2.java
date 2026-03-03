package com.example.evaluacionm4;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        MaterialButton btnLinkedIn = findViewById(R.id.btnLinkedIn);
        MaterialButton btnWhatsapp = findViewById(R.id.btnWhatsapp);
        MaterialButton btnCall = findViewById(R.id.btnCall);
        MaterialButton btnEmail = findViewById(R.id.btnEmail);

        btnLinkedIn.setOnClickListener(v -> openUrl("https://www.linkedin.com/in/pilar-olate-carri%C3%B3n-3589b3160/"));

        btnWhatsapp.setOnClickListener(v -> {
            // Opción segura: abrir chat por wa.me (funciona si WhatsApp está instalado)
            openUrl("https://wa.me/56931119380?text=Hola%20te%20contacto%20por%20la%20app");
        });

        btnCall.setOnClickListener(v -> {
            // ACTION_DIAL NO requiere permiso (no llama directo, abre marcador)
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+56931119380"));
            startActivity(intent);
        });

        btnEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("polatecarrion@gmail.com"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Contacto desde AboutMe");
            intent.putExtra(Intent.EXTRA_TEXT, "Hola, te escribo desde la app...");
            startActivity(Intent.createChooser(intent, "Enviar correo"));
        });
    }

    private void openUrl(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        // Si no hay app para abrirlo, evitar crash:
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, "No hay una app para abrir este enlace", Toast.LENGTH_SHORT).show();
        }


    }
}