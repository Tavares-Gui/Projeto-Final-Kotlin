package com.example.app_de_coordenacao_motora_e_aprendizagem

import android.content.Context
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment

class PontuacoesFragment : Fragment() {

    private lateinit var layoutPontuacoes: LinearLayout
    private lateinit var prefs: android.content.SharedPreferences

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_pontuacoes, container, false)
        layoutPontuacoes = view.findViewById(R.id.layoutPontuacoes)
        prefs = requireContext().getSharedPreferences("PontuacoesJogo1", Context.MODE_PRIVATE)

        exibirPontuacoes()

        return view
    }

    private fun exibirPontuacoes() {
        layoutPontuacoes.removeAllViews()

        val btnReset = Button(context).apply {
            text = "🔄 Reiniciar Todas as Pontuações"
            setOnClickListener {
                prefs.edit().clear().apply()
                Toast.makeText(context, "Todas as pontuações foram reiniciadas!", Toast.LENGTH_SHORT).show()
                exibirPontuacoes()
            }
        }
        layoutPontuacoes.addView(btnReset)

        val todasPontuacoes = prefs.all.toSortedMap()

        val titulo = TextView(context).apply {
            text = "🏆 Ranking de Pontuações do Jogo 1"
            textSize = 20f
            setPadding(0, 10, 0, 20)
        }
        layoutPontuacoes.addView(titulo)

        if (todasPontuacoes.isEmpty()) {
            val txt = TextView(context).apply {
                text = "Nenhuma pontuação registrada ainda."
                textSize = 16f
            }
            layoutPontuacoes.addView(txt)
        } else {
            val pontuacoesPorJogador = mutableMapOf<String, MutableList<Pair<String, Int>>>()

            for ((chave, valor) in todasPontuacoes) {
                val partes = chave.split("_")
                val nome = partes[0]
                val pontos = valor as Int
                if (!pontuacoesPorJogador.containsKey(nome)) {
                    pontuacoesPorJogador[nome] = mutableListOf()
                }
                pontuacoesPorJogador[nome]?.add(Pair(chave, pontos))
            }

            for ((nome, pontosList) in pontuacoesPorJogador) {
                pontosList.sortBy { it.first }
                pontosList.forEachIndexed { index, (chaveOriginal, pontos) ->

                    val itemLayout = LinearLayout(context).apply {
                        orientation = LinearLayout.HORIZONTAL
                        gravity = Gravity.CENTER_VERTICAL
                    }

                    val txt = TextView(context).apply {
                        text = "👤 ${nome}_${index + 1} — $pontos pts"
                        textSize = 16f
                        setPadding(0, 8, 16, 8)
                    }

                    val btnDelete = Button(context).apply {
                        text = "🗑️"
                        setOnClickListener {
                            prefs.edit().remove(chaveOriginal).apply()
                            Toast.makeText(context, "Pontuação removida!", Toast.LENGTH_SHORT).show()
                            exibirPontuacoes()
                        }
                    }

                    val btnEdit = Button(context).apply {
                        text = "✏️"
                        setOnClickListener {
                            val editText = EditText(context).apply {
                                hint = "Novo nome do jogador"
                                setText(nome)
                            }
                            AlertDialog.Builder(requireContext())
                                .setTitle("Editar Nome do Jogador")
                                .setView(editText)
                                .setPositiveButton("Salvar") { dialog, _ ->
                                    val novoNome = editText.text.toString().trim()
                                    if (novoNome.isNotEmpty() && novoNome != nome) {
                                        val partes = chaveOriginal.split("_")
                                        val numeroJogo = if (partes.size > 1) partes[1] else "1"
                                        val novaChave = "${novoNome}_$numeroJogo"
                                        prefs.edit().remove(chaveOriginal).putInt(novaChave, pontos).apply()
                                        Toast.makeText(context, "Nome atualizado!", Toast.LENGTH_SHORT).show()
                                        exibirPontuacoes()
                                    }
                                    dialog.dismiss()
                                }
                                .setNegativeButton("Cancelar") { dialog, _ -> dialog.dismiss() }
                                .show()
                        }
                    }

                    itemLayout.addView(txt)
                    itemLayout.addView(btnEdit)
                    itemLayout.addView(btnDelete)
                    layoutPontuacoes.addView(itemLayout)
                }
            }
        }
    }
}
