package com.example.app_de_coordenacao_motora_e_aprendizagem

import android.app.AlertDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import androidx.fragment.app.commit

class JogosFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_jogos, container, false)

        val btnJogo1 = view.findViewById<Button>(R.id.btnJogo1)
        val btnJogo2 = view.findViewById<Button>(R.id.btnJogo2)
        val btnTutorialJogo1 = view.findViewById<ImageButton>(R.id.btnTutorialJogo1)
        val btnTutorialJogo2 = view.findViewById<ImageButton>(R.id.btnTutorialJogo2)

        btnTutorialJogo1.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Tutorial - Jogo 1 (Cores)")
                .setMessage("No Jogo 1, o jogador deve identificar as cores corretas o mais rápido possível para ganhar pontos!")
                .setPositiveButton("Entendi") { dialog, _ -> dialog.dismiss() }
                .show()
        }

        btnTutorialJogo2.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Tutorial - Jogo 2")
                .setMessage("Em breve!")
                .setPositiveButton("Entendi") { dialog, _ -> dialog.dismiss() }
                .show()
        }

        btnJogo1.setOnClickListener {
            parentFragmentManager.commit {
                replace(R.id.fragment_container, Jogo1Fragment())
                addToBackStack(null)
            }
        }

        btnJogo2.setOnClickListener {
        }


        return view
    }
}
