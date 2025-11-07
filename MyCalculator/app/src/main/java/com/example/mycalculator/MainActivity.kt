package com.example.mycalculator  // Adapte à ton package

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Déclarations des vues (ajoute-les si manquantes)
    private lateinit var tvResult: TextView
    private lateinit var etNumber1: EditText
    private lateinit var etNumber2: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnSubtract: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialisation des vues (ajoute-les si manquantes)
        tvResult = findViewById(R.id.textViewResult)
        etNumber1 = findViewById(R.id.editTextNumber1)
        etNumber2 = findViewById(R.id.editTextNumber2)
        btnAdd = findViewById(R.id.buttonAdd)
        btnSubtract = findViewById(R.id.buttonSubtract)

        // Événements des boutons
        btnAdd.setOnClickListener {
            calculer(true)  // Addition
        }
        btnSubtract.setOnClickListener {
            calculer(false)  // Soustraction
        }
    }

    private fun calculer(isAddition: Boolean) {
        val num1 = etNumber1.text.toString().toDoubleOrNull()
        val num2 = etNumber2.text.toString().toDoubleOrNull()

        if (num1 == null || num2 == null) {
            Toast.makeText(this, "Veuillez entrer des nombres valides", Toast.LENGTH_SHORT).show()
            return
        }

        val result = if (isAddition) num1 + num2 else num1 - num2
        tvResult.text = "Résultat : $result"  // C'est probablement la ligne 26
    }
}
  