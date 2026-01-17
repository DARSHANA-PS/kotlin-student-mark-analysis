import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)

    print("Enter first number: ")
    val a = sc.nextInt()

    print("Enter second number: ")
    val b = sc.nextInt()

    print("Choose operation (+, -, *, /): ")
    val op = sc.next()

    when (op) {
        "+" -> println("Result = ${a + b}")
        "-" -> println("Result = ${a - b}")
        "*" -> println("Result = ${a * b}")
        "/" -> {
            if (b != 0)
                println("Result = ${a / b}")
            else
                println("Cannot divide by zero")
        }
        "%" -> println("Result = ${a % b}")
        else -> println("Invalid operation")
    }
}
