package org.example.org.example.lessons.lesson29.homewroks

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.OffsetDateTime
import java.time.Period
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.Temporal

private val boomerFromDate = LocalDate.of(1945, 12, 31)
private val boomerEndDate = LocalDate.of(1965, 1, 1)
private val zoomerStartDate = LocalDate.of(1996, 12, 31)
private val zoomerEndDate = LocalDate.of(2013, 1, 1)

fun main() {

    val curTimeInst = Instant.now()
    println(curTimeInst.toEpochMilli())


    val myBirthday = LocalDate.of(1978, 3, 15)
    println(myBirthday)


    val periodFromMyBirthdayToNow = Period.between(myBirthday, LocalDate.now())
    println(periodFromMyBirthdayToNow.years)


    val task5LocalDate = LocalDate.of(2024, 12, 15)
    val task5LocalTime = LocalTime.of(20, 12, 15)
    val task5LocalDateTime = LocalDateTime.of(2024, 12, 15, 20, 20, 20)
    val task5ZonedDateTime = ZonedDateTime.of(2024, 2, 26, 10, 0, 0, 0, ZoneId.of("Europe/Madrid"))
    val task5ZonedOffset = OffsetDateTime.of(2024, 2, 26, 10, 0, 0, 0, ZoneOffset.of("+03:00"))
    val task5Else = Instant.now()
    myFormatData(task5LocalDate)
    myFormatData(task5LocalTime)
    myFormatData(task5LocalDateTime)
    myFormatData(task5ZonedDateTime)
    myFormatData(task5ZonedOffset)
    myFormatData(task5Else)


    identifyGeneration(myBirthday)


    val task7data1 = LocalDate.of(2023, 2, 25)
    val task7data2 = LocalDate.of(2024, 2, 25)
    val formaterTask7: (LocalDate) -> String = { it.format(DateTimeFormatter.ofPattern("MM-dd")) }
    println(formaterTask7(task7data1.plusDays(10)))
    println(formaterTask7(task7data2.plusDays(10)))
}

fun myFormatData(temporal: Temporal) {
    when (temporal) {
        is LocalDate -> temporal.format(DateTimeFormatter.ofPattern("yyyy-dd-MM"))
        is LocalTime -> temporal.format(DateTimeFormatter.ofPattern("HH:mm:ss"))
        is LocalDateTime -> temporal.format(DateTimeFormatter.ofPattern("yyyy-dd-MM HH:mm:ss"))
        is ZonedDateTime -> temporal.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss ZZZ"))
        is OffsetDateTime -> temporal.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss ZZZ"))
        else -> {
            temporal.toString()
        }
    }.also { println(it) }
}

fun isoFormatData(temporal: Temporal) {
    when (temporal) {
        is LocalDate -> temporal.format(DateTimeFormatter.ISO_LOCAL_DATE)
        is LocalTime -> temporal.format(DateTimeFormatter.ISO_LOCAL_TIME)
        is LocalDateTime -> temporal.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        is ZonedDateTime -> temporal.format(DateTimeFormatter.ISO_ZONED_DATE_TIME)
        is OffsetDateTime -> temporal.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)
        else -> {
            temporal.toString()
        }
    }.also { println(it) }
}



fun identifyGeneration(birthDay: LocalDate) {
    when {
        birthDay.isAfter(boomerFromDate) && birthDay.isBefore(boomerEndDate) -> "Бумер"
        birthDay.isAfter(zoomerStartDate) && birthDay.isBefore(zoomerEndDate) -> "Зумер"
        else -> "Не определено"
    }.also { println(it) }
}