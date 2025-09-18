data class Calculator(val num1: Int, val num2: Int) {
    fun operate(operation: (Int, Int) -> Int): Int {
        return operation(num1, num2)
    }
}

// Lambda expressions for different operations
val addition: (Int, Int) -> Int = { a, b -> a + b }
val subtraction: (Int, Int) -> Int = { a, b -> a - b }
val multiplication: (Int, Int) -> Int = { a, b -> a * b }
val division: (Int, Int) -> Int = { a, b -> if (b == 0) throw IllegalArgumentException("Cannot divide by zero") else a / b }

fun main() {
    println("Enter two numbers:")
    val num1 = readLine()?.toIntOrNull() ?: 0
    val num2 = readLine()?.toIntOrNull() ?: 0

    val calculator = Calculator(num1, num2)

    println("Enter the operation (+, -, *, /):")
    val operator = readLine()

    val result: Int = when (operator) {
        "+" -> calculator.operate(addition)
        "-" -> calculator.operate(subtraction)
        "*" -> calculator.operate(multiplication)
        "/" -> calculator.operate(division)
        else -> throw IllegalArgumentException("Invalid operator")
  }

    println("Result: $result")
}
