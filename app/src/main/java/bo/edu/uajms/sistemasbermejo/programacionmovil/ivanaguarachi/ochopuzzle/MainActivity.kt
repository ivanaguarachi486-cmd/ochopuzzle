package bo.edu.uajms.sistemasbermejo.programacionmovil.ivanaguarachi.ochopuzzle

import android.os.Bundle
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private val buttons = Array(4) { arrayOfNulls<ImageButton>(4) }
    private var emptyRow = 3
    private var emptyCol = 3
    private val initialImages = Array(4) { arrayOfNulls<Int>(4) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        buttons[0][0] = findViewById(R.id.btn1_1)
        buttons[0][1] = findViewById(R.id.btn1_2)
        buttons[0][2] = findViewById(R.id.btn1_3)
        buttons[0][3] = findViewById(R.id.btn1_4)
        buttons[1][0] = findViewById(R.id.btn2_1)
        buttons[1][1] = findViewById(R.id.btn2_2)
        buttons[1][2] = findViewById(R.id.btn2_3)
        buttons[1][3] = findViewById(R.id.btn2_4)
        buttons[2][0] = findViewById(R.id.btn3_1)
        buttons[2][1] = findViewById(R.id.btn3_2)
        buttons[2][2] = findViewById(R.id.btn3_3)
        buttons[2][3] = findViewById(R.id.btn3_4)
        buttons[3][0] = findViewById(R.id.btn4_1)
        buttons[3][1] = findViewById(R.id.btn4_2)
        buttons[3][2] = findViewById(R.id.btn4_3)
        buttons[3][3] = findViewById(R.id.btn4_4)

        initialImages[0][0] = R.drawable.fila_1_columna_1
        initialImages[0][1] = R.drawable.fila_1_columna_2
        initialImages[0][2] = R.drawable.fila_1_columna_3
        initialImages[0][3] = R.drawable.fila_1_columna_4
        initialImages[1][0] = R.drawable.fila_2_columna_1
        initialImages[1][1] = R.drawable.fila_2_columna_2
        initialImages[1][2] = R.drawable.fila_2_columna_3
        initialImages[1][3] = R.drawable.fila_2_columna_4
        initialImages[2][0] = R.drawable.fila_3_columna_1
        initialImages[2][1] = R.drawable.fila_3_columna_2
        initialImages[2][2] = R.drawable.fila_3_columna_3
        initialImages[2][3] = R.drawable.fila_3_columna_4
        initialImages[3][0] = R.drawable.fila_4_columna_1
        initialImages[3][1] = R.drawable.fila_4_columna_2
        initialImages[3][2] = R.drawable.fila_4_columna_3
        initialImages[3][3] = 0

        reiniciartablero()

        for (i in 0 until 4) {
            for (j in 0 until 4) {
                buttons[i][j]?.setOnClickListener {
                    mover(i, j)
                }
            }
        }

        // Reiniciar
        findViewById<ImageButton>(R.id.imageButton4)?.setOnClickListener {
            reiniciartablero()
            activarbotones(true)
        }

        // Desordenar
        findViewById<ImageButton>(R.id.imageButton3)?.setOnClickListener {
            reiniciartablero()
            activarbotones(true)
            mezclar(50)
        }
    }

    private fun reiniciartablero() {
        for (i in 0 until 4) {
            for (j in 0 until 4) {
                if (initialImages[i][j] != 0) {
                    buttons[i][j]?.setImageResource(initialImages[i][j]!!)
                    buttons[i][j]?.tag = initialImages[i][j]
                } else {
                    buttons[i][j]?.setImageDrawable(null)
                    buttons[i][j]?.tag = 0
                    emptyRow = i
                    emptyCol = j
                }
            }
        }
    }


    private fun movsinComp(row: Int, col: Int) {
        if ((kotlin.math.abs(row - emptyRow) == 1 && col == emptyCol) ||
            (kotlin.math.abs(col - emptyCol) == 1 && row == emptyRow)) {

            buttons[emptyRow][emptyCol]?.setImageDrawable(buttons[row][col]?.drawable)
            buttons[emptyRow][emptyCol]?.tag = buttons[row][col]?.tag

            buttons[row][col]?.setImageDrawable(null)
            buttons[row][col]?.tag = 0

            emptyRow = row
            emptyCol = col
        }
    }


    private fun mover(row: Int, col: Int) {
        movsinComp(row, col)
        if (Ordenado()) {
            Toast.makeText(this, "¡Felicidades! Puzzle completado", Toast.LENGTH_LONG).show()
            activarbotones(false)
        }
    }

    private fun mezclar(moves: Int) {
        repeat(moves) {
            when (Random.nextInt(1, 5)) {
                1 -> probarmov(emptyRow - 1, emptyCol)
                2 -> probarmov(emptyRow + 1, emptyCol)
                3 -> probarmov(emptyRow, emptyCol + 1)
                4 -> probarmov(emptyRow, emptyCol - 1)
            }
        }
    }

    private fun probarmov(row: Int, col: Int) {
        if (row in 0..3 && col in 0..3) {
            movsinComp(row, col)
        }
    }

    private fun Ordenado(): Boolean {
        for (i in 0 until 4) {
            for (j in 0 until 4) {
                val expected = initialImages[i][j]
                val actual = buttons[i][j]?.tag as? Int ?: 0
                if (expected != actual) {
                    return false
                }
            }
        }
        return true
    }

    private fun activarbotones(enable: Boolean) {
        for (i in 0 until 4) {
            for (j in 0 until 4) {
                buttons[i][j]?.isEnabled = enable
            }
        }
    }
}
