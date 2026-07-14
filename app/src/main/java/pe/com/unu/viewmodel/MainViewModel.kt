package pe.com.unu.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import pe.com.unu.enums.Operation

class MainViewModel : ViewModel() {
    private val _resultText = MutableLiveData<String>()
    val resultText: LiveData<String> get() = _resultText

    private val _message = MutableLiveData<String>()
    val message: LiveData<String> get() = _message

    fun operate(txtNum1: String, txtNum2: String, operation: Operation) {
        if (txtNum1.isBlank() || txtNum2.isBlank()) {
            _message.value = "Please, enter two numbers"
            return
        }

        val num1 = txtNum1.toDouble()
        val num2 = txtNum2.toDouble()

        val result = when (operation) {
            Operation.ADD -> num1 + num2
            Operation.SUBTRACT -> num1 - num2
            Operation.MULTIPLY -> num1 * num2
            Operation.DIVIDE -> {
                if (num2 <= 0.0) {
                    _message.value = "Cannot divide by zero"
                    return
                }
                num1 / num2
            }
        }

        _resultText.value = "Result: $result"
    }
}