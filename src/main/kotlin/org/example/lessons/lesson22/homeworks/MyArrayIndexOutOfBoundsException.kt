package org.example.org.example.lessons.lesson22.homeworks

class MyArrayIndexOutOfBoundsException(
    cause: ArrayIndexOutOfBoundsException
) : RuntimeException(
    "my message throw",
    cause
)