class Person(var firstName: String, var lastName: String) {

    // the init blocks will always execute before the secondary constructor
    init {
        println("This is the first init")
    }

    //secondary constructor
    constructor(): this("Harry", "Potter"){
        println("This is the secondary constructor")
    }

    init {
        println("This is the second init")
    }
}