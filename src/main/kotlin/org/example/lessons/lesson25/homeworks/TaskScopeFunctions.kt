package org.example.org.example.lessons.lesson25.homeworks

fun main() {

    val galkinAlex = Employee(
        "Alex",
        18,
        "seller"
    )
    galkinAlex.apply {
        if (email.isBlank()) {
            email = "${name.lowercase()}@mail.com"
        }
        if (department.isBlank()) {
            department = "it"
        }
    }

    val log: (Person) -> Unit = { persona ->
        println("name: ${persona.name}")
        println("age:  ${persona.age}")
        println("email:  ${persona.email}")
    }

    val sam = Person(
        "Sam",
        30
    )

    sam.also(log)


    val bob = Person(
        "Bob",
        25
    )
    val bobManager = with(bob) {
        Employee(
            name,
            age,
            "manager"
        )
    }

    val john = Person(
        "John",
        27
    )
    val johnGuard = john.run {
        Employee(
            name,
            age,
            "security"
        )
    }

    johnGuard.apply {
        if (email.isBlank()) {
            email = "${name.lowercase()}@mail.com"
        }
        if (department.isBlank()) {
            department = "it"
        }
    }


    val hiring: (Person?) -> Employee? = { pers ->
        pers?.let {
            Employee(
                pers.name,
                pers.age,
                position = "it"
            )
        }
    }

    val andy = Person(
        "Andy",
        50
    )
    val andyBoss = hiring(andy)
}