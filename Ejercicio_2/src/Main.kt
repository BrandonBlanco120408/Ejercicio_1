fun main() {

    print("Ingrese el monto inicial (M): ")
    val M = readln().toDouble()

    print("Ingrese el interés anual (I): ")
    val I = readln().toDouble()

    print("Ingrese la cantidad de años (X): ")
    val X = readln().toInt()

    var monto = M

    print(monto)

    for (i in 1..X) {
        monto = monto + (monto * I / 100)
        print(", $monto")
    }
}