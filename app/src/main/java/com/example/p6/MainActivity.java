package com.example.p6;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide; // Importar Glide

public class MainActivity extends AppCompatActivity {

    ImageView imgMoto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imgMoto = findViewById(R.id.imgMoto);

        // USANDO GLIDE
        // Glide es poderoso porque carga la imagen en segundo plano,
        // la ajusta al tamaño y la guarda en caché.
        Glide.with(this)
                .load(R.drawable.mt09) // Aquí cargamos tu imagen mt09
                .centerCrop()          // La recorta para que llene el espacio sin deformarse
                .into(imgMoto);        // ¿Dónde la pongo? En imgMoto
    }
}