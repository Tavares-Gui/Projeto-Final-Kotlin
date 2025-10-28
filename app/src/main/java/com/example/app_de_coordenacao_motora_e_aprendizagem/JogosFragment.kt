package com.example.app_de_coordenacao_motora_e_aprendizagem

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.commit

class JogosFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_jogos, container, false)

        val btnJogo1 = view.findViewById<Button>(R.id.btnJogo1)
        val btnJogo2 = view.findViewById<Button>(R.id.btnJogo2)

        btnJogo1.setOnClickListener {
            parentFragmentManager.commit {
                replace(R.id.fragmentContainerView, Jogo1Fragment())
                addToBackStack(null)
            }
        }

        btnJogo2.setOnClickListener {
            Toast.makeText(requireContext(), "Jogo 2 em desenvolvimento!", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}
