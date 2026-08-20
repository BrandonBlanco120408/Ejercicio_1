fun main() {

    print("Ingrese la cantidad de términos N: ")
    val n = readln().toInt()

    var impar = 0
    var par = 1

    for (i in 1..n) {

        if (i == 1) {
            print("0")
        } else if (i == 2) {
            print(", 1")
        } else if (i % 2 != 0) {
            impar += 4
            print(", $impar")
        } else {
            par *= 2
            print(", $par")
        }
    }
}