package com.example.schedulewidget

import java.util.Calendar

data class Lesson(
    val num: String,
    val time: String,
    val subject: String,
    val teacher: String,
    val room: String,
    val weekType: String
)

val daysOfWeek = listOf("Понедельник", "Вторник", "Среда", "Четверг", "Пятница")

val rawSchedule = mapOf(
    "Понедельник" to listOf(
        Lesson("1", "08:30\n09:50", "Классный час", "Шангареева Я.Р.", "103 СТ", "1"),
        Lesson("2", "10:00\n11:20", "Основы бережливого производства", "Иноземцев В.В.", "111 ЛК", "1"),
        Lesson("3", "12:00\n13:20", "Окно", "", "", "ALL"),
        Lesson("4", "14:00\n15:20", "МДК 01.01", "Голубков А.В.", "8 М", "1"),
        Lesson("5", "15:30\n16:50", "Безопасность жизнедеятельности", "Мустаева А.Р.", "203 УК", "1")
    ),
    "Вторник" to listOf(
        Lesson("1", "08:30\n09:50", "Окно", "", "", "ALL"),
        Lesson("2", "10:00\n11:20", "Основы термодинамики", "Мастерова О.Ю.", "9 М", "2"),
        Lesson("3", "12:00\n13:20", "МДК 04.01", "Иноземцев В.В.", "111 ЛК", "2"),
        Lesson("4", "14:00\n15:20", "МДК 01.01", "Калинушкин В.А.", "220 ЛК", "2"),
        Lesson("5", "15:30\n16:50", "МДК 01.01", "Голубков А.В.", "8 М", "2")
    ),
    "Среда" to listOf(
        Lesson("1", "08:30\n09:50", "Безопасность жизнедеятельности", "Мустаева А.Р.", "203 УК", "2"),
        Lesson("2", "10:00\n11:20", "МДК 03.01", "Закирова Л.Р.", "105 ЛК", "2"),
        Lesson("3", "12:00\n13:20", "Основы бережливого производства", "Иноземцев В.В.", "111 ЛК", "2"),
        Lesson("4", "14:00\n15:20", "МДК 01.01", "Калинушкин В.А.", "220 ЛК", "2"),
        Lesson("5", "15:30\n16:50", "МДК 04.01", "Иноземцев В.В.", "111 ЛК", "2")
    ),
    "Четверг" to listOf(
        Lesson("1", "08:30\n09:50", "МДК 01.01", "Калинушкин В.А.", "220 ЛК", "2"),
        Lesson("2", "10:00\n11:20", "МДК 03.01", "Закирова Л.Р.", "105 ЛК", "2"),
        Lesson("3", "12:00\n13:20", "Окно", "", "", "ALL"),
        Lesson("4", "14:00\n15:20", "Физическая культура", "Казакова И.М.", "СЗ УК", "2"),
        Lesson("5", "15:30\n16:50", "МДК 04.01", "Иноземцев В.В.", "111 ЛК", "2")
    ),
    "Пятница" to listOf(
        Lesson("1", "08:30\n09:50", "МДК 01.01", "Голубков А.В.", "8 М", "1"),
        Lesson("2", "10:00\n11:20", "Иностранный язык (1 п/г)", "Ахметова А.З.", "309 УК", "1"),
        Lesson("2", "10:00\n11:20", "Иностранный язык (2 п/г)", "Сачкова О.А.", "410 УК", "1"),
        Lesson("3", "12:00\n13:20", "Основы термодинамики", "Мастерова О.Ю.", "9 М", "1"),
        Lesson("5", "15:30\n16:50", "МДК 04.01", "Иноземцев В.В.", "111 ЛК", "1")
    )
)

fun getCurrentWeekType(): String {
    val calendar = Calendar.getInstance()
    val baseCalendar = Calendar.getInstance().apply {
        set(2026, Calendar.DECEMBER, 11)
    }
    val diffInMillis = calendar.timeInMillis - baseCalendar.timeInMillis
    val diffInWeeks = (diffInMillis / (1000 * 60 * 60 * 24 * 7)).toInt()
    return if (diffInWeeks % 2 == 0) "1" else "2"
}

fun getTodayIndex(): Int {
    val cal = Calendar.getInstance()
    return when (cal.get(Calendar.DAY_OF_WEEK)) {
        Calendar.MONDAY -> 0
        Calendar.TUESDAY -> 1
        Calendar.WEDNESDAY -> 2
        Calendar.THURSDAY -> 3
        Calendar.FRIDAY -> 4
        else -> 0
    }
}
