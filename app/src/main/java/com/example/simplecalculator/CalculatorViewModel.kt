package com.example.simplecalculator

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CalculatorViewModel : ViewModel() {

    //2 state variables (expression for inputFromUser)  (result)output


    private var _userExpression = MutableStateFlow("")  // pvt we can modify in view model
    val userExpression: StateFlow<String> = _userExpression //read only   expose from vm


    private var _result = MutableStateFlow("")  // pvt we can modify in view model
    val result: StateFlow<String> = _result   // read only

    fun onButtonClick(input: String) {

        when (input) {
            "AC" -> {
                _userExpression.value = ""
                _result.value = ""
            }

            "C" -> {
                if (_userExpression.value.isNotEmpty()) {
                    _userExpression.value = _userExpression.value.dropLast(1)
                }
            }


            "=" -> {
                try {
                    val evaluated = evaluateExpression(_userExpression.value)
                    _result.value = if (evaluated.isNaN()) "Error" else evaluated.toString()
                } catch (e: Exception) {
                    _result.value = "Error"
                }
            }

            else -> {
                _userExpression.value += input
            }
        }

    }


    //Simplified BODMAS evaluation
    private fun evaluateExpression(exp: String): Double {
        val numbers= ArrayDeque<Double>()
        val operators = ArrayDeque<Char>()

        var i = 0

        while (i < exp.length) {

            val c = exp[i]

            when {
                c == ' ' -> i++

                c.isDigit() || c == '.' -> {
                    var num = " "

                    while (i < exp.length && (exp[i].isDigit() || exp[i] == '.')) {
                        num = num + exp[i]
                        i++
                    }

                    numbers.addLast(num.toDouble())
                    continue
                }

                //percentage %

                c == '%' -> {
                    if (numbers.isNotEmpty()) {
                        val last = numbers.removeLast()
                        numbers.addLast(last / 100)
                    }
                }


            //operators
            isOperator(c) -> {
                while (operators.isNotEmpty() && precedence(operators.last()) >= precedence(c)) {
                    val op = operators.removeLast()
                    val b = numbers.removeLast()
                    val a = numbers.removeLast()
                    numbers.addLast(applyOp(a, b, op))
                }
                operators.addLast(c)
            }
        }
            i++

        }

        // Finish remaining ops
        while (operators.isNotEmpty()) {
            val op = operators.removeLast()
            val b = numbers.removeLast()
            val a = numbers.removeLast()
            numbers.addLast(applyOp(a, b, op))
        }


        return numbers.last()

    }
        private fun precedence(op: Char): Int {
            return when (op) {
                '+', '-' -> 1
                '*', '/', '%' -> 2
                else -> 0
            }
        }

        private fun isOperator(c: Char): Boolean = c in listOf('+', '-', '*', '/', '%')

        private fun applyOp(a: Double, b: Double, op: Char): Double {
            return when (op) {
                '+' -> a + b
                '-' -> a - b
                '*' -> a * b
                '/' -> if (b != 0.0) a / b else Double.NaN
                '%' -> a * (b / 100)
                else -> 0.0
            }
        }


    }
