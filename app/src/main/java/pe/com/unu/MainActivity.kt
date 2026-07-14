package pe.com.unu

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import pe.com.unu.enums.Operation
import pe.com.unu.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()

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

        // get values
        setObservers(tvResult)

        btnCalculate.setOnClickListener {
            val txtNum1 = etNumber1.text.toString()
            val txtNum2 = etNumber2.text.toString()
            val selectedOp = rgOperations.checkedRadioButtonId

            val operation = when (selectedOp) {
                R.id.rbAdd -> Operation.ADD
                R.id.rbSub -> Operation.SUBTRACT
                R.id.rbMult -> Operation.MULTIPLY
                R.id.rbDiv -> Operation.DIVIDE
                else -> Operation.ADD
            }

            viewModel.operate(txtNum1, txtNum2, operation)
        }
    }

    private fun setObservers(tvResult: TextView) {
        viewModel.resultText.observe(this) { newResult ->
            tvResult.text = newResult
        }
        viewModel.message.observe(this) { message ->
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
    }
}