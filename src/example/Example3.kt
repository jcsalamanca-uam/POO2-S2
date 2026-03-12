package example

fun saludar(){
    println("Hola mundo")
}

fun saludar(nombre: String ):String{
    return "Hola $nombre, mucho gusto."
}

fun sumar(num1: Int, num2: Int):Int= num1 + num2

fun acceder (name: String, pw:String):Boolean{
    return name == "admin" && pw== "123"
}

fun calcularSalario(salario: Double, inss: Double = 0.07)
:Double = salario *(1+inss)

fun main (args: Array<String>) {

    val salario = calcularSalario(1000.0)
    println(salario)

    val nSalario = calcularSalario(inss=0.1, salario= 1000.0)
    println(nSalario)

   val estado = acceder(pw= "123", name = "admin")







}