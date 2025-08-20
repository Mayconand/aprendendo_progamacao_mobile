package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);;


        Button botaoConfig = (Button)findViewById(R.id.button_configuracao);
        Button botaoSobre = (Button)findViewById(R.id.button_sobre);
        Button botaoSair = (Button)findViewById(R.id.button_sair);
        Button btnjogo = (Button)findViewById(R.id.button_jogo);
        botaoConfig.setOnClickListener(this);
        botaoSobre.setOnClickListener(this);
        botaoSair.setOnClickListener(this);
        btnjogo.setOnClickListener(this);
    }



    @Override
    protected void onStart() {
        super.onStart();

        Toast.makeText(this, "Eu apareci aqui", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        Toast.makeText(this, "Destruindo em 3 2 1, boommmm", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onClick(View view) {
        if(view.getId()==R.id.button_sair){
            Toast.makeText(this, "Destruindo em 3 2 1, boommmm", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}