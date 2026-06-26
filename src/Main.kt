fun main() {
    //11.1
    print("Введите целое число x: ")
    val x = readLine()!!.toInt()
    print("Введите целое число y: ")
    val y = readLine()!!.toInt()

    val obekt1 = Roditel(x, y)
    obekt1.poluchitInfo()
    obekt1.kvadratMenshego()

    //11.2
    print("Введите вещественное число z: ")
    val z = readLine()!!.toDouble()

    val obekt2 = Potomok(x, y, z)
    obekt2.proizvodstvoZ()
}

//11.1
open class Roditel(val x: Int, val y: Int) {
    fun poluchitInfo() {
        println("Поле x = " + x + ", Поле y = " + y)
    }

    fun kvadratMenshego() {
        var min = x
        if (y < x) {
            min = y
        }
        println("Квадрат меньшего числа: " + (min * min))
    }
}

//11.2
class Potomok(x: Int, y: Int, val z: Double) : Roditel(x, y) {
    fun proizvodstvoZ() {
        var min = x
        if (y < x) {
            min = y
        }
        println("Произведение z на меньшее число: " + (z * min))
    }
}

//11.3
open class Partiya(val nazvanie: String, val chislennost: Double, val procentGolosov: Double) {
    fun vyvestiInfo() {
        println("Партия: " + nazvanie + ", Численность: " + chislennost + " тыс., Процент: " + procentGolosov + "%")
    }

    open fun rasschitatKachestvo() {
        println("Качество Q: " + (0.3 * chislennost + 0.7 * procentGolosov))
    }
}

class PartiyaUroven2(nazvanie: String, chislennost: Double, procentGolosov: Double, val p: Double) : Partiya(nazvanie, chislennost, procentGolosov) {
    override fun rasschitatKachestvo() {
        val q = 0.3 * chislennost + 0.7 * procentGolosov
        if (chislennost > p) {
            println("Перекрытое качество Qp: " + (1.2 * q))
        } else {
            println("Перекрытое качество Qp: " + (0.8 * q))
        }
    }
}