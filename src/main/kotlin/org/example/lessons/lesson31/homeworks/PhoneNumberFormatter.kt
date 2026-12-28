package org.example.org.example.lessons.lesson31.homeworks

class PhoneNumberFormatter {
    fun formatPhoneNumber(input: String): String {
        return formatPhone(purePhoneNumber(input))
    }

    private fun purePhoneNumber(str: String): String {

        return str.replace("\\D".toRegex(), "") // Удаляем все нецифровые символы
            .let { pureInput ->
                if (pureInput.length !in 10..11) {
                    throw IllegalArgumentException("incorrect length number")
                }
                if (pureInput.length == 10 && !(pureInput.startsWith("7") || pureInput.startsWith("8"))) {
                    "7$pureInput"
                } else if (pureInput.length == 11 && (pureInput.startsWith("7") || pureInput.startsWith("8"))) {
                    pureInput
                } else {
                    throw IllegalArgumentException("incorrect code")
                }
            }
            .let { normalized ->
                if (normalized.startsWith("7") || normalized.startsWith("8")) {
                    "+7" + normalized.substring(1)
                } else {
                    throw IllegalArgumentException("incorrect prefix")
                }
            }
    }

    private fun formatPhone(str: String): String {
        return str.let {
            "+7 (${it.substring(2, 5)}) ${it.substring(5, 8)}-${it.substring(8, 10)}-${it.substring(10)}"
        }
    }
}