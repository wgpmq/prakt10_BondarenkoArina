package prakt10

open class MobileOperator : AbstractOperatorTemplate, PrintableInfo {

    constructor() : super()

    constructor(name: String, costPerMinute: Double, coverageArea: Double) :
            super(name, costPerMinute, coverageArea)

    override fun calculateQ(): Double {
        return 100 * coverageArea / costPerMinute
    }

    override fun info(): String {
        return """
            Оператор мобильной связи
            Название: $name
            Стоимость 1 минуты: $costPerMinute
            Площадь покрытия: $coverageArea
            Q = ${"%.2f".format(calculateQ())}
        """.trimIndent()
    }

    override fun printInfo(): String = info()
    override fun task(): String {
        return ""
    }

    open fun calculateQp(): Double {
        TODO("Not yet implemented")
    }
}
