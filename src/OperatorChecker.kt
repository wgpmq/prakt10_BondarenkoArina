package prakt10

class OperatorChecker {
    fun check(operator: MobileOperator){
        if(operator.calculateQ()>3000){
            println("хороший оператор")
        }else{
            println("плохой оператор")
        }
    }
}