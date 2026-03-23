package prakt10

abstract class AbstractOperatorTemplate(
    open val name: String,
    open val costPerMinute: Double,
    open val coverageArea: Double
) {
    constructor() : this("Без названия", 0.0, 0.0)

    abstract fun calculateQ(): Double
    abstract fun info(): String
}
