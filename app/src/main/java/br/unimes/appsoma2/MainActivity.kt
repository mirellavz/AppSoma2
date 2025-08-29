package br.unimes.appsoma2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btn_dividir)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtNum1 = findViewById<EditText>(R.id.edt_num1)
        val edtNum2 = findViewById<EditText>(R.id.edt_num2)
        val btnSoma = findViewById<Button>(R.id.btn_somar)
        val btnSubtrair = findViewById<Button>(R.id.btn_subtrair)
        val btnMultiplicar = findViewById<Button>(R.id.btn_multiplicar)
        val btnDividir =findViewById<Button>(R.id.btn_dividir)
        btnSoma.setOnClickListener {
            val num1= edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val soma = num1+num2
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Resultado")
            builder.setMessage("A soma é:  $soma")
            val alert = builder.create()
            alert.show()
            edtNum1.text.clear()
            edtNum2.text.clear()
            btnSubtrair.setOnClickListener {
                val num1 = edtNum1.text.toString().toInt()
                val num2 = edtNum2.text.toString().toInt()
                val subtracao = num1 - num2

                val builder = AlertDialog.Builder(this)
                builder.setTitle("Resultado")
                builder.setMessage("A subtração é: $subtracao")
                val alert = builder.create()
                alert.show()

                edtNum1.text.clear()
                edtNum2.text.clear()
            }

            btnMultiplicar.setOnClickListener {
                val num1 = edtNum1.text.toString().toInt()
                val num2 = edtNum2.text.toString().toInt()
                val multiplicacao = num1 * num2

                val builder = AlertDialog.Builder(this)
                builder.setTitle("Resultado")
                builder.setMessage("A multiplicação é: $multiplicacao")
                val alert = builder.create()
                alert.show()

                edtNum1.text.clear()
                edtNum2.text.clear()
            }

            btnDividir.setOnClickListener {
                val num1 = edtNum1.text.toString().toDouble()
                val num2 = edtNum2.text.toString().toDouble()

                if (num2 == 0.0) {
                    val builder = AlertDialog.Builder(this)
                    builder.setTitle("Erro")
                    builder.setMessage("Não é possível dividir por zero!")
                    val alert = builder.create()
                    alert.show()
                } else {
                    val divisao = num1 / num2
                    val builder = AlertDialog.Builder(this)
                    builder.setTitle("Resultado")
                    builder.setMessage("A divisão é: $divisao")
                    val alert = builder.create()
                    alert.show()
                }

                edtNum1.text.clear()
                edtNum2.text.clear()
            }


        }
    }
}