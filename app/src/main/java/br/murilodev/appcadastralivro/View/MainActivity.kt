package br.murilodev.appcadastralivro.View

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.murilodev.appcadastralivro.Model.Livro
import br.murilodev.appcadastralivro.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(R.layout.activity_main) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->

            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtTitulo = findViewById<EditText>(R.id.edt_titulo)
        val edtAutor = findViewById<EditText>(R.id.edt_autor)
        val edtEditora = findViewById<EditText>(R.id.edt_editora)
        val edtAno = findViewById<EditText>(R.id.edt_ano)

        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar)
        val fabAvanca = findViewById<FloatingActionButton>(R.id.fab_avanca2)

        var livro = Livro("Livro não cadastrado", "", "", "")

        btnCadastrar.setOnClickListener {
            val titulo = edtTitulo.text.toString()
            val autor = edtAutor.text.toString()
            val editora = edtEditora.text.toString()
            val ano = edtAno.text.toString()

            livro = Livro(titulo, autor, editora, ano)

            alertaSucesso()
            edtTitulo.text.clear()
            edtAutor.text.clear()
            edtEditora.text.clear()
            edtAno.text.clear()
        }

        fabAvanca.setOnClickListener {
            val intent = Intent(this, LivroActivity::class.java)
            intent.putExtra("tituloLivro", livro.titulo)
            intent.putExtra("autorLivro", livro.autor)
            intent.putExtra("editoraLivro", livro.editora)
            intent.putExtra("anoLivro", livro.ano)
            startActivity(intent)
        }
    }

    fun alertaSucesso(){
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Sucesso")
        builder.setMessage("Produto Cadastrado")
        val alert = builder.create()
        alert.show()
    }
}
