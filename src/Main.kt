fun main() {
    var ant: Int? = null
    var por: Double = 0.0
    var smn: Double = 0.0
    var bono: Double = 0.0
    println("Ingrese los años de antigüedad: ")
    ant = readln().toInt()
    println("Ingrese el salario mínimo nacional: ")
    smn = readln().toDouble()
    when (ant) {
        in 0..2-> por = 0.0
        in 0..5-> por = 5.0
        in 0..8-> por = 11.0
        in 0..11-> por = 18.0
        in 0..14-> por = 26.0
        in 0..17-> por = 34.0
        in 0..23-> por = 42.0
        else -> por = 50.0
    }
    bono = smn * 3 * por/100;
    print("corresponde $por% y el bono es $bono")
}