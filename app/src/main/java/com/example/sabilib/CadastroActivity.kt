package com.example.sabilib

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class CadastroActivity : AppCompatActivity() {

    // (Declarações omitidas por brevidade, mas devem estar no seu código)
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
        setupToolbar() // <--- Chamada para configurar a seta

        btnCadastrar.setOnClickListener {
            // ... (Sua lógica de validação aqui)
        }
    }

    // Configura a Toolbar e HABILITA O ÍCONE DE VOLTAR
    private fun setupToolbar() {
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        // 1. Define a Toolbar do XML como a barra de ação principal
        setSupportActionBar(toolbar)

        // 2. ESSA LINHA ADICIONA O ÍCONE DE SETA DE VOLTAR
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Oculta o título
        supportActionBar?.setDisplayShowTitleEnabled(false)
    }

    // 3. ESSA FUNÇÃO DEFINE O QUE ACONTECE QUANDO A SETA É CLICADA
    override fun onSupportNavigateUp(): Boolean {
        // Ação padrão: Voltar para a Activity anterior (ou fechar a atual)
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    // (As funções setupViews(), validateFields() e clearFields() devem estar completas aqui)
    private fun setupViews() {
        // Inicialize todas as suas views aqui
        editNome = findViewById(R.id.edit_nome_completo)
        editMatricula = findViewById(R.id.edit_matricula)
        editCurso = findViewById(R.id.edit_curso)
        editCpf = findViewById(R.id.edit_cpf)
        editTelefone = findViewById(R.id.edit_telefone)
        editEmail = findViewById(R.id.edit_email)
        btnCadastrar = findViewById(R.id.btn_cadastrar)
    }

    // (Restante das funções...)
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