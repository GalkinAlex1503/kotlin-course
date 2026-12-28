package org.example.org.example.lessons.lesson30.org.example.lessons.lesson31.homeworks

import org.example.org.example.lessons.lesson31.homeworks.PhoneNumberFormatter
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class PhoneNumberFormatterTest {
    @ParameterizedTest
    @MethodSource("providePhoneNumberFormatter")
    fun `should formatted phone number by format`(
        inputPhone: String,
        expectedPhone: String
    ) {
        val formattedPhone = PhoneNumberFormatter().formatPhoneNumber(inputPhone)
        assertEquals(expectedPhone, formattedPhone, "телефон преобразован верно")
    }

    @ParameterizedTest
    @MethodSource("provideInvalidPhoneNumber")
    fun `should throw exception for invalid phone number`(inputPhone: String) {
        assertFailsWith<IllegalArgumentException>("Телефон имеет неверный формат") {
            PhoneNumberFormatter().formatPhoneNumber(inputPhone)
        }
    }

    companion object {
        @JvmStatic
        fun providePhoneNumberFormatter(): List<Array<out Any>> = listOf(
            arrayOf("8 (922) 941-11-11", "+7 (922) 941-11-11"),
            arrayOf("79229411112", "+7 (922) 941-11-12"),
            arrayOf("+7 922 941 11 13", "+7 (922) 941-11-13"),
            arrayOf("9229411114", "+7 (922) 941-11-14"),
            arrayOf("abc +7 922 941 11 15", "+7 (922) 941-11-15")
        )

        @JvmStatic
        fun provideInvalidPhoneNumber(): List<Array<out Any>> = listOf(
            arrayOf("12345"),
            arrayOf("+1 (922) 941-11-11")
        )
    }
}