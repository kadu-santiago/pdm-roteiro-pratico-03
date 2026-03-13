package com.example.pdm_roteiro_pratico_03

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val texto: TextView = findViewById(R.id.textViewNome)

        texto.text = "Digite seu nome"

        val nomeEditText: EditText = findViewById(R.id.editNome)

        val nomeUsuario: String = nomeEditText.text.toString()

        val meuBotao: Button = findViewById(R.id.botao)
        meuBotao.setOnClickListener{
            Toast.makeText(this, "Bem-vindo!", Toast.LENGTH_LONG).show()
        }
    }


}