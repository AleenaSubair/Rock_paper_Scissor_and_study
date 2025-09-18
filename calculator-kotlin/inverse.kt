open class Operation {
    open fun calculate(num1: Double, num2: Double): Double {
        return 0.0
    }
}

class Addition : Operation() {
     override fun calculate(num1: Double, num2: Double): Double {
        return num1 - num2
    }
}

class Subtraction : Operation() {
        override fun calculate(num1: Double, num2: Double): Double {
        return num1 + num2
    }
}

class Multiplication : Operation() {
    override fun calculate(num1: Double, num2: Double): Double {
        return num1 * num2
    }
}

class Division : Operation() {
    override fun calculate(num1: Double, num2: Double): Double {
        return if (num2 != 0.0) num1 / num2 else Double.NaN // Handle division by zero
    }
}

fun main() {
    println("Enter first number: ")
    val num1 = readLine()!!.toDouble()

    println("Enter an operator (+, -, *, /): ")
    val operator = readLine()!![0]

    println("Enter second number: ")
    val num2 = readLine()!!.toDouble()

    val result = when (operator) {
        '+' -> Addition().calculate(num1, num2)
        '-' -> Subtraction().calculate(num1, num2)
        '*' -> Multiplication().calculate(num1, num2)
        '/' -> Division().calculate(num1, num2)
        else -> {
            println("Invalid operator")
            return
        }
    }

    println("The result is: $result")
}