package prakt10

fun readText(prompt: String): String {
    while (true) {
        print(prompt)
        val input = readLine()?.trim()

        if (input.isNullOrEmpty()) {
            println("Ошибка: поле не должно быть пустым.")
            continue
        }

        if (input.any { it.isDigit() }) {
            println("Ошибка: в тексте не должно быть цифр.")
            continue
        }

        if (!input.any { it.isLetter() }) {
            println("Ошибка: введите текст буквами.")
            continue
        }

        return input
    }
}

fun readPositiveDouble(prompt: String): Double {
    while (true) {
        print(prompt)
        val input = readLine()?.trim()

        if (input.isNullOrEmpty()) {
            println("Ошибка: поле не должно быть пустым.")
            continue
        }

        val number = input.replace(',', '.').toDoubleOrNull()

        if (number == null) {
            println("Ошибка: нужно ввести число, а не буквы.")
            continue
        }

        if (number <= 0) {
            println("Ошибка: число должно быть больше 0.")
            continue
        }

        return number
    }
}

fun readYesNo(prompt: String): Boolean {
    while (true) {
        print(prompt)
        val input = readLine()?.trim()?.lowercase()

        when (input) {
            "да", "д", "yes", "y" -> return true
            "нет", "н", "no", "n" -> return false
            else -> println("Ошибка: введите 'да' или 'нет'.")
        }
    }
}

fun main() {
    val report = OperatorReport()
    val checker = OperatorChecker()

    println("Введите данные для первого оператора:")
    val name = readText("Название оператора: ")
    val cost = readPositiveDouble("Стоимость 1 минуты: ")
    val area = readPositiveDouble("Площадь покрытия: ")

    val operator1 = MobileOperator(name, cost, area)

    val hasFee = readYesNo("Есть плата за каждое соединение? (да/нет): ")

    val operator2 = MobileOperatorWithConnectionFee(name, cost, area, hasFee)

    println("РЕЗУЛЬТАТ")
    report.show(operator1)
    checker.check(operator1)
    println()
    report.show(operator2)
    checker.check(operator2)
}
