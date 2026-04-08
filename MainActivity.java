package com.example.hamburgueriaz;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int quantidade = 0;

    EditText nomeCliente;
    CheckBox bacon, queijo, onion;
    TextView txtQuantidade, txtResumo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nomeCliente = findViewById(R.id.nomeCliente);
        bacon = findViewById(R.id.checkboxBacon);
        queijo = findViewById(R.id.checkboxQueijo);
        onion = findViewById(R.id.checkboxOnion);

        txtQuantidade = findViewById(R.id.txtQuantidade);
        txtResumo = findViewById(R.id.txtResumo);
    }

    public void somar(View view) {
        quantidade++;
        atualizarQuantidade();
    }

    public void subtrair(View view) {
        if (quantidade > 0) {
            quantidade--;
        }
        atualizarQuantidade();
    }

    private void atualizarQuantidade() {
        txtQuantidade.setText(String.valueOf(quantidade));
    }

    public void enviarPedido(View view) {

        String nome = nomeCliente.getText().toString();

        boolean temBacon = bacon.isChecked();
        boolean temQueijo = queijo.isChecked();
        boolean temOnion = onion.isChecked();

        int precoBase = 20;
        int precoTotal = precoBase;

        if (temBacon) precoTotal += 2;
        if (temQueijo) precoTotal += 2;
        if (temOnion) precoTotal += 3;

        precoTotal *= quantidade;

        String resumo =
                "Nome: " + nome +
                "\nTem Bacon? " + (temBacon ? "Sim" : "Não") +
                "\nTem Queijo? " + (temQueijo ? "Sim" : "Não") +
                "\nTem Onion Rings? " + (temOnion ? "Sim" : "Não") +
                "\nQuantidade: " + quantidade +
                "\nPreço final: R$ " + precoTotal;

        txtResumo.setText(resumo);

        // INTENT EMAIL
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_SUBJECT, "Pedido de " + nome);
        intent.putExtra(Intent.EXTRA_TEXT, resumo);

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }
    }
}
