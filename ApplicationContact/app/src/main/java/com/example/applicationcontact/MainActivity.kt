package com.example.applicationcontact  // Adapte à ton package

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ContactActivity : AppCompatActivity() {

    // Déclarations simples
    private lateinit var editTextName: EditText
    private lateinit var editTextPhone: EditText
    private lateinit var editTextEmail: EditText
    private lateinit var editTextAddress: EditText
    private lateinit var radioFriend: RadioButton
    private lateinit var radioFamily: RadioButton
    private lateinit var radioWork: RadioButton
    private lateinit var buttonAdd: Button
    private lateinit var buttonReset: Button
    private lateinit var textViewDisplay: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialisation des vues
        editTextName = findViewById(R.id.editTextName)
        editTextPhone = findViewById(R.id.editTextPhone)
        editTextEmail = findViewById(R.id.editTextEmail)
        editTextAddress = findViewById(R.id.editTextAddress)
        radioFriend = findViewById(R.id.radioFriend)
        radioFamily = findViewById(R.id.radioFamily)
        radioWork = findViewById(R.id.radioWork)
        buttonAdd = findViewById(R.id.buttonAdd)
        buttonReset = findViewById(R.id.buttonReset)
        textViewDisplay = findViewById(R.id.textViewDisplay)

        // Événements des boutons

        buttonAdd.setOnClickListener {
            ajouterContact()
        }
        buttonReset.setOnClickListener {
            reinitialiser()
        }
    }

    private fun ajouterContact() {
        val nom = editTextName.text.toString().trim()
        val phone = editTextPhone.text.toString().trim()
        val email = editTextEmail.text.toString().trim()
        val address = editTextAddress.text.toString().trim()

        // Validation simple
        if (nom.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Nom et téléphone requis", Toast.LENGTH_SHORT).show()
            return
        }

        // Récupérer la catégorie
        val category = when {
            radioFriend.isChecked -> "Ami"
            radioFamily.isChecked -> "Famille"
            radioWork.isChecked -> "Travail"
            else -> "Non spécifiée"
        }

        // Afficher le contact
        val contactInfo = "Nom: $nom\nTéléphone: $phone\nEmail: $email\nAdresse: $address\nCatégorie: $category"
        textViewDisplay.text = contactInfo
        Toast.makeText(this, "Contact ajouté !", Toast.LENGTH_SHORT).show()
    }

    private fun reinitialiser() {
        editTextName.text.clear()
        editTextPhone.text.clear()
        editTextEmail.text.clear()
        editTextAddress.text.clear()
        radioFriend.isChecked = false
        radioFamily.isChecked = false
        radioWork.isChecked = false
        textViewDisplay.text = "Contacts ajoutés apparaîtront ici"
        Toast.makeText(this, "Formulaire réinitialisé", Toast.LENGTH_SHORT).show()
    }
}