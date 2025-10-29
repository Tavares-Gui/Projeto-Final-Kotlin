package com.example.app_de_coordenacao_motora_e_aprendizagem;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.Map;
import java.util.TreeMap;

public class PontuacoesJogo1Fragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_pontuacoes_jogo1, container, false);

        LinearLayout layoutPontuacoes = view.findViewById(R.id.layoutPontuacoes);

        SharedPreferences prefs = requireContext().getSharedPreferences("PontuacoesJogo1", Context.MODE_PRIVATE);
        Map<String, ?> todasPontuacoes = new TreeMap<>(prefs.getAll());

        if (todasPontuacoes.isEmpty()) {
            TextView txt = new TextView(getContext());
            txt.setText("Nenhuma pontuação registrada ainda.");
            txt.setTextSize(18);
            layoutPontuacoes.addView(txt);
        } else {
            for (Map.Entry<String, ?> entrada : todasPontuacoes.entrySet()) {
                String jogador = entrada.getKey();
                int pontos = (int) entrada.getValue();

                TextView txt = new TextView(getContext());
                txt.setText("👤 " + jogador + " — " + pontos + " pts");
                txt.setTextSize(18);
                layoutPontuacoes.addView(txt);
            }
        }

        return view;
    }
}
