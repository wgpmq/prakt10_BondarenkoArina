package prakt10

class MobileOperatorWithConnectionFee : MobileOperator {

    val hasConnectionFee: Boolean

    constructor() : super() {
        hasConnectionFee = false
    }

    constructor(
        name: String,
        costPerMinute: Double,
        coverageArea: Double,
        hasConnectionFee: Boolean
    ) : super(name, costPerMinute, coverageArea) {
        this.hasConnectionFee = hasConnectionFee
    }

     override fun calculateQp(): Double {
        val baseQ = super.calculateQ()
         return if (hasConnectionFee) 0.7 * baseQ else 1.5 * baseQ
    }

    override fun info(): String {
        return super.info() +
                "\nПлата за каждое соединение: ${if (hasConnectionFee) "есть" else "нет"}" +
                "\nQp = ${"%.2f".format(calculateQp())}"
    }
}
