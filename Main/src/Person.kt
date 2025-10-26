class Person(val firstName: String = "Peter", val lastName: String = "Harry") {
    var nickName: String? = null

        // overriding the default setter and getter
        set(value) {
            field = value
            println("New nickname is $value")
        }

        get() {
            println("The returned value is $field")
            return field
        }



//    // the init blocks will always execute before the secondary constructor
//    init {
//        println("This is the first init")
//    }
//
//    //secondary constructor
//    constructor(): this("Harry", "Potter"){
//        println("This is the secondary constructor")
//    }
//
//    init {
//        println("This is the second init")
//    }
}