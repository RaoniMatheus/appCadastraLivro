package br.murilodev.appcadastralivro.View

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.murilodev.appcadastralivro.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class LivroActivity : AppCompatActivity(R.layout.activity_livro) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txvTitulo = findViewById<TextView>(R.id.txv_titulo)
        val txvAutor = findViewById<TextView>(R.id.txv_autor)
        val txvEditora = findViewById<TextView>(R.id.txv_editora)
        val txvAno = findViewById<TextView>(R.id.txv_ano)
        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_volta)

        txvTitulo.text  = intent.getStringExtra("tituloLivro")
        txvAutor.text   = intent.getStringExtra("autorLivro")
        txvEditora.text = intent.getStringExtra("editoraLivro")
        txvAno.text     = intent.getStringExtra("anoLivro")

        fabVolta.setOnClickListener { finish() }
    }
}
