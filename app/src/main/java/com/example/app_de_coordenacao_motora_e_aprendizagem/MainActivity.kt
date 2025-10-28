package com.example.app_de_coordenacao_motora_e_aprendizagem

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.app_de_coordenacao_motora_e_aprendizagem.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Fragment inicial
        replaceFragment(JogosFragment())

        binding.bottomNavigation.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_jogos -> replaceFragment(JogosFragment())
                R.id.nav_pontuacoes -> replaceFragment(PontuacoesFragment())
                R.id.nav_conquistas -> replaceFragment(ConquistasFragment())
            }
            true
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragmentContainerView, Jogo1Fragment())
            .commit()
    }
}