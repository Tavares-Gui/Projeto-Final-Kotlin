package com.example.app_de_coordenacao_motora_e_aprendizagem;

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

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_jogo1, container, false);

        quadradoCor = view.findViewById(R.id.quadradoCor);
        inputResposta = view.findViewById(R.id.inputResposta);
        txtResultado = view.findViewById(R.id.txtResultado);
        Button btnVerificar = view.findViewById(R.id.btnVerificar);

        mostrarCorAtual();

        btnVerificar.setOnClickListener(v -> verificarResposta());

        return view;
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

        // Verifica se acabou o jogo
        if (indiceAtual < coresNomes.length) {
            // Mostra próxima cor com pequeno atraso para o jogador ver o resultado
            quadradoCor.postDelayed(this::mostrarCorAtual, 800);
        } else {
            encerrarJogo();
        }
    }

    private void encerrarJogo() {
        Toast.makeText(getContext(), "Fim do jogo! Pontuação: " + pontuacao + "/" + coresNomes.length, Toast.LENGTH_LONG).show();

        // Volta para a tela inicial (JogosFragment)
        if (getActivity() != null) {
            getActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new JogosFragment())
                    .commit();
        }
    }
}
