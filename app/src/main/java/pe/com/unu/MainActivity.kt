package pe.com.unu

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // components
        val etNumber1 = findViewById<EditText>(R.id.etNumber1)
        val etNumber2 = findViewById<EditText>(R.id.etNumber2)
        val rgOperations = findViewById<RadioGroup>(R.id.rgOperations)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // click on btn
        btnCalculate.setOnClickListener {

            // empty
            val txtNum1 = etNumber1.text.toString()
            val txtNum2 = etNumber2.text.toString()
            if (txtNum1.isBlank() || txtNum2.isBlank()) {
                Toast.makeText(this, "Please, enter two numbers", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // operating
            val num1 = txtNum1.toDouble()
            val num2 = txtNum2.toDouble()
            var result = 0.0

            val selectedOp = rgOperations.checkedRadioButtonId
            when (selectedOp) {
                R.id.rbAdd -> result = num1 + num2
                R.id.rbSub -> result = num1 - num2
                R.id.rbMult -> result = num1 * num2
                R.id.rbDiv -> {
                    if (num2 == 0.0) {
                        Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }
                    result = num1 / num2
                }
            }

            tvResult.text = "Result: $result"
        }
    }
}