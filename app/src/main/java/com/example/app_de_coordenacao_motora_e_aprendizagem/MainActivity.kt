package com.example.app_de_coordenacao_motora_e_aprendizagem

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var bottomNavigationView: BottomNavigationView

    private val jogosFragment = JogosFragment()
    private val pontuacoesFragment = PontuacoesFragment()
    private val conquistasFragment = ConquistasFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bottomNavigationView = findViewById(R.id.bottomNavigationView)

        supportFragmentManager.beginTransaction()
            .add(R.id.fragment_container, jogosFragment)
            .commit()

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_jogos -> {
                    loadFragment(jogosFragment)
                    true
                }
                R.id.nav_pontuacoes -> {
                    loadFragment(pontuacoesFragment)
                    true
                }
                R.id.nav_conquistas -> {
                    loadFragment(conquistasFragment)
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        val transaction = supportFragmentManager.beginTransaction()

        supportFragmentManager.fragments.forEach {
            transaction.hide(it)
        }

        if (supportFragmentManager.fragments.contains(fragment)) {
            transaction.show(fragment)
        } else {
            transaction.add(R.id.fragment_container, fragment)
        }

        transaction.commit()
    }
}

