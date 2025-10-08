package com.example.sabilib // MANTENHA O SEU PACOTE CORRETO!

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class EsqueceuSenhaActivity : AppCompatActivity() {

    private lateinit var editEmail: EditText
    private lateinit var btnEnviar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContentView(R.layout.activity_esqueceu_senha)

        setupViews()
        setupToolbar()

        btnEnviar.setOnClickListener {
            if (validateField()) {
                val email = editEmail.text.toString()

               
                Toast.makeText(this, "Link de recuperação enviado para $email!", Toast.LENGTH_LONG).show()

              
                finish()
            }
        }
    }

 
    private fun setupToolbar() {
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)
    }


    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }


    private fun setupViews() {
       
        editEmail = findViewById(R.id.edit_email_recuperacao)
        btnEnviar = findViewById(R.id.btn_enviar)
    }


    private fun validateField(): Boolean {
        val email = editEmail.text.toString()
        if (email.isBlank()) {
            editEmail.error = "Por favor, preencha seu e-mail institucional."
            return false
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editEmail.error = "Formato de e-mail inválido."
            return false
        }
        return true
    }
}
