//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    val car = Car()
    car.brand = "Volvo"
    car.year = 2020
    car.model = "Mustag"
    val newVehicle = Vehicle("Ford", "Mustang", 1967)
    println("Your vehicle is ${newVehicle.brand} made in ${newVehicle.year}")
    println(newVehicle.drive())

    val person = Person()
    person.nickName = "Harrison"
    person.nickName = "Kofison"
    println(person.nickName)

//    for(i in 10 downTo 1 step 2){
//        println(i)
//    }


//   var name = "Julius"
//    println("Hello " + name)
//
//    var firstName: String
//    firstName = "Kojo"
//    println(firstName)
//
//    // val is for constant varaible
//    // var variables can be changed
//    val game = "football"
//    println(game)
//
//    // data types in kotlin
//    var myNum = 5 // Int
//    var doubleNum = 1.34 // double
//    var myLetter = 'D' //Char
//    var myBoolean = true // Boolean
//    var myText = "Hello" //String
//
//    // specifying the type in variable declaration
//    var newNumber: Int = 30
//    var newDoubleNumber: Double = 23.78
//    var newLetter: Char = 'D'
//    var newText: String = "Hello"
//    println(name.plus(game))
//    println("My name is $name and i like $game")
//
//    // when keyword is like a switch case in java
//    var day = 3
//    val result = when (day){
//        1 -> "Monday"
//        2 -> "Tuesday"
//        3 -> "Wednesday"
//        4 -> "Thursday"
//        5 -> "Friday"
//        6 -> "Saturday"
//        7 -> "Sunday"
//        else -> "Invalid day number"
//    }
//    println(result)
//// arrays
//    val cars = arrayOf("Volvo", "BMW", "Toyota", "Corolla")
//    for (car in cars){
//        println(car)
//    }
//
//    if("volvo" in cars) println("Existed") else println("Not in the list")
//
//    for(x in 1..7){
//        println(x)
//    }
//    myFunction()
//    greeting("Julius", 23)
//    val sum = addition(5, 19)
//    println(sum)
//
//}
//
//fun myFunction(){
//    println("This is my first function in kotlin")
//}
//
//fun greeting(fname: String, age: Int){
//    println("Hello, $fname. You are $age year(s) old")
//}
//
//// function with a return value
//fun addition(x: Int, y: Int): Int{
//    return x + y
}