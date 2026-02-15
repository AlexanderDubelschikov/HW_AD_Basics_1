package ad.resume

fun main() {

    var amount = readln().toDouble()
    val nowFee = amount * 0.0075
    val minFee = 35

    if (nowFee < minFee){
        println("$minFee рублей.")
    } else
    {
     println("$nowFee рублей.")
    }
}