package com.example.forca_integradoana;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;

public class telajogo extends AppCompatActivity implements View.OnClickListener {
    private ImageView imagem;
    private ArrayList<Integer> lista_imagens, listaidbutton;
    private ArrayList<String> listaPalavras;
    private int indice_lista_imagens,conta_erro,conta_acerto;
    private TextView texto,txt_okay,txt_erro;
    private String palavra;
    private char[] estado;
    private Button b1;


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
        imagem = findViewById(R.id.imageView2);
        indice_lista_imagens = -1;
        lista_imagens = new ArrayList<Integer>();
        lista_imagens.add(R.drawable.forca_1_9);
        lista_imagens.add(R.drawable.forca_2_9);
        lista_imagens.add(R.drawable.forca_3_9);
        lista_imagens.add(R.drawable.forca_4_9);
        lista_imagens.add(R.drawable.forca_5_9);
        lista_imagens.add(R.drawable.forca_6_9);
        lista_imagens.add(R.drawable.forca_7_9);
        lista_imagens.add(R.drawable.forca_8_9);
        lista_imagens.add(R.drawable.forca_9_9);
        lista_imagens.add(R.drawable.forca_10_9);
        lista_imagens.add(R.drawable.forca_11_9);
        b1 = findViewById(R.id.id1);
        b1.setOnClickListener(this);


        conta_acerto=0;
        conta_erro=0;
        txt_erro= find

        listaPalavras = new ArrayList<String>();
        listaPalavras.add("CRIATURA");
        listaPalavras.add("MORTE");
        listaPalavras.add("NATUREZA");
        listaPalavras.add("BELEZA");
        listaPalavras.add("LIBERDADE");
        listaPalavras.add("CORAGEM");
        listaPalavras.add("SEREIA");
        listaPalavras.add("CHINCHILA");
        listaPalavras.add("INDIANO");
        listaPalavras.add("HEBRAICO");

        texto = findViewById(R.id.textView);
        listaidbutton = new ArrayList<Integer>();
        listaidbutton.add(R.id.id1);
        listaidbutton.add(R.id.id2);
        listaidbutton.add(R.id.id3);
        listaidbutton.add(R.id.id4);
        listaidbutton.add(R.id.id5);
        listaidbutton.add(R.id.id6);
        listaidbutton.add(R.id.id7);
        listaidbutton.add(R.id.id8);
        listaidbutton.add(R.id.id9);
        listaidbutton.add(R.id.id10);
        listaidbutton.add(R.id.id11);
        listaidbutton.add(R.id.id12);
        listaidbutton.add(R.id.id13);
        listaidbutton.add(R.id.id14);
        listaidbutton.add(R.id.id15);
        listaidbutton.add(R.id.id16);
        listaidbutton.add(R.id.id17);
        listaidbutton.add(R.id.id18);
        listaidbutton.add(R.id.id19);
        listaidbutton.add(R.id.id20);
        listaidbutton.add(R.id.id21);
        listaidbutton.add(R.id.id22);
        listaidbutton.add(R.id.id23);
        listaidbutton.add(R.id.id24);
        listaidbutton.add(R.id.id25);
        listaidbutton.add(R.id.id26);

        for (int j = 0; j < listaidbutton.size(); j++) {
            Button b = findViewById(listaidbutton.get(j));
            b.setOnClickListener(this);
        }

    }

    public void inicializaJogo() {
        imagem.setImageResource(R.drawable.forca_0_9);
        indice_lista_imagens=0;
        palavra = sorteiaPalavra();
        estado = new char[palavra.length()];
        for (int i = 0; i < estado.length; i++) {
            estado[i] = '_';
        }
    }

    public void verificaletra(char c) {
        boolean status = false;
        for (int i = 0; i < palavra.length(); i++) {
            if (palavra.charAt(i) == c) {
                status = true;
                estado[i] = c;
            }
        }
        if(!status){
            atualizaforca();
            conta_erro++;
            txt_erro.setText(Integer.toString(conta_erro)+"/"+ Integer.toString(lista_imagens.size()));

        }
        else{
            atualizaTexto();
            conta_acerto++;
            txt_okay.setText(Integer.toString((conta_acerto)));

        }
        checaterminou();
    }


        public void atualizaTexto () {
            String temporaria = new String();
            temporaria = "";
            for (int i = 0; i < estado.length; i++) {
                temporaria += estado[i] + " ";
            }
            texto.setText(temporaria);
        }

        public String sorteiaPalavra () {
            String retorno = new String();
            Collections.shuffle(listaPalavras);
            retorno = listaPalavras.get(0);
            return retorno;

        }
        public void atualizaforca () {
            imagem.setImageResource(lista_imagens.get(indice_lista_imagens));
            indice_lista_imagens++;

        }
        @Override
        public void onClick (View v){
            Button b=(Button)v;
            verificaletra(b.getText().toString().charAt(0));
            b.setEnabled(false);
        }
    }
