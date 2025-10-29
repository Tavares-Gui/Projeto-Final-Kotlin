package com.example.app_de_coordenacao_motora_e_aprendizagem;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Jogo1Fragment extends Fragment {

    private View quadradoCor;
    private EditText inputResposta;
    private TextView txtResultado;

    private final String[] coresNomes = {
            "vermelho", "amarelo", "azul", "rosa", "roxo", "verde", "laranja", "preto", "marrom"
    };

    private final int[] coresValores = {
            Color.RED, Color.YELLOW, Color.BLUE, Color.rgb(255, 105, 180),
            Color.MAGENTA, Color.GREEN, Color.rgb(255, 165, 0), Color.BLACK, Color.rgb(139, 69, 19)
    };

    private int indiceAtual = 0;
    private int pontuacao = 0;

    private String nomeJogador = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_jogo1, container, false);

        quadradoCor = view.findViewById(R.id.quadradoCor);
        inputResposta = view.findViewById(R.id.inputResposta);
        txtResultado = view.findViewById(R.id.txtResultado);
        Button btnVerificar = view.findViewById(R.id.btnVerificar);

        btnVerificar.setOnClickListener(v -> verificarResposta());

        pedirNomeJogador();

        return view;
    }

    private void pedirNomeJogador() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Digite seu nome:");

        final EditText input = new EditText(getContext());
        input.setHint("Seu nome");
        builder.setView(input);

        builder.setPositiveButton("OK", (dialog, which) -> {
            nomeJogador = input.getText().toString().trim();

            if (nomeJogador.isEmpty()) {
                Toast.makeText(getContext(), "Você precisa digitar um nome!", Toast.LENGTH_SHORT).show();
                pedirNomeJogador();
            } else {
                embaralharCores();
                mostrarCorAtual();
            }
        });

        builder.setCancelable(false);
        builder.show();
    }

    private void embaralharCores() {
        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < coresNomes.length; i++) {
            indices.add(i);
        }
        Collections.shuffle(indices);

        String[] coresNomesEmbaralhadas = new String[coresNomes.length];
        int[] coresValoresEmbaralhados = new int[coresValores.length];

        for (int i = 0; i < indices.size(); i++) {
            int idx = indices.get(i);
            coresNomesEmbaralhadas[i] = coresNomes[idx];
            coresValoresEmbaralhados[i] = coresValores[idx];
        }

        System.arraycopy(coresNomesEmbaralhadas, 0, coresNomes, 0, coresNomes.length);
        System.arraycopy(coresValoresEmbaralhados, 0, coresValores, 0, coresValores.length);
    }

    private void mostrarCorAtual() {
        if (indiceAtual < coresNomes.length) {
            quadradoCor.setBackgroundColor(coresValores[indiceAtual]);
            txtResultado.setText("");
            inputResposta.setText("");
        }
    }

    private void verificarResposta() {
        String resposta = inputResposta.getText().toString().trim().toLowerCase();

        if (resposta.isEmpty()) {
            Toast.makeText(getContext(), "Digite uma cor!", Toast.LENGTH_SHORT).show();
            return;
        }

        String corCerta = coresNomes[indiceAtual];

        if (resposta.equals(corCerta)) {
            pontuacao++;
            txtResultado.setText("✅ Correto! Era " + corCerta);
        } else {
            txtResultado.setText("❌ Errado! Era " + corCerta);
        }

        indiceAtual++;

        if (indiceAtual < coresNomes.length) {
            quadradoCor.postDelayed(this::mostrarCorAtual, 1000);
        } else {
            encerrarJogo();
        }
    }

    private void encerrarJogo() {
        Context ctx = requireContext();
        SharedPreferences prefs = ctx.getSharedPreferences("PontuacoesJogo1", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        int tentativa = 1;
        for (String chave : prefs.getAll().keySet()) {
            if (chave.startsWith(nomeJogador + "_")) {
                tentativa++;
            }
        }

        String chave = nomeJogador + "_" + tentativa;
        editor.putInt(chave, pontuacao);
        editor.apply();

        Toast.makeText(ctx, "🎉 Fim do jogo! Pontuação salva: " + pontuacao, Toast.LENGTH_LONG).show();

        quadradoCor.postDelayed(() -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new JogosFragment())
                        .commit();
            }
        }, 2000);
    }
}
