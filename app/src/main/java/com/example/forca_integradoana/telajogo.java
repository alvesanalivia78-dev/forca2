package com.example.forca_integradoana;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class telajogo extends AppCompatActivity implements View.OnClickListener {
     private ImageView imagem;
     private ArrayList<Integer> lista_imagens;
     private int indice_lista_imagens;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_telajogo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        imagem= findViewById(R.id.imageView2);
        indice_lista_imagens = -1;
        lista_imagens = new ArrayList<Integer>();
        lista_imagens.add (R.drawable.forca_1_9);
        lista_imagens.add (R.drawable.forca_2_9);
        lista_imagens.add (R.drawable.forca_3_9);
        lista_imagens.add (R.drawable.forca_4_9);
        lista_imagens.add (R.drawable.forca_5_9);
        lista_imagens.add (R.drawable.forca_6_9);
        lista_imagens.add (R.drawable.forca_7_9);
        lista_imagens.add (R.drawable.forca_8_9);
        lista_imagens.add (R.drawable.forca_9_9);
        lista_imagens.add (R.drawable.forca_10_9);
        lista_imagens.add (R.drawable.forca_11_9);


    }

    @Override
    public void onClick(View v) {

    }
}