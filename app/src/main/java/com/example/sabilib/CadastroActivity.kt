package com.example.sabilib

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class CadastroActivity : AppCompatActivity() {

    private lateinit var editNome: EditText
    private lateinit var editMatricula: EditText
    private lateinit var editCurso: EditText
    private lateinit var editCpf: EditText
    private lateinit var editTelefone: EditText
    private lateinit var editEmail: EditText
    private lateinit var btnCadastrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        setupViews()
        setupToolbar()

        btnCadastrar.setOnClickListener {
          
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
       
        editNome = findViewById(R.id.edit_nome_completo)
        editMatricula = findViewById(R.id.edit_matricula)
        editCurso = findViewById(R.id.edit_curso)
        editCpf = findViewById(R.id.edit_cpf)
        editTelefone = findViewById(R.id.edit_telefone)
        editEmail = findViewById(R.id.edit_email)
        btnCadastrar = findViewById(R.id.btn_cadastrar)
    }


    private fun validateFields(): Boolean {
        var isValid = true
        val fields = listOf(editNome, editMatricula, editCurso, editCpf, editTelefone, editEmail)
        fields.forEach { field ->
            if (field.text.isBlank()) {
                field.error = "Campo obrigatório."
                isValid = false
            }
        }
        if (editMatricula.text.length < 5) {
            editMatricula.error = "A matrícula deve ter no mínimo 5 dígitos."
            isValid = false
        }
        return isValid
    }

    private fun clearFields() {
        editNome.text.clear()
        editMatricula.text.clear()
        editCurso.text.clear()
        editCpf.text.clear()
        editTelefone.text.clear()
        editEmail.text.clear()
        editNome.requestFocus()
    }
}
