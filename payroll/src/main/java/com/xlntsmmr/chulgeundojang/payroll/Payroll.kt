package com.xlntsmmr.chulgeundojang.payroll

import java.time.Duration
import java.time.LocalDateTime

//fun workedMinutes(shift: Shift): Long? {
//    val end = shift.end
//    if(end == null){
//        return null
//    }
//    val total = Duration.between(shift.start, end).toMinutes()
//    val worked = total - shift.breakMinutes
//    if(worked < 0){
//        return 0
//    }
//    return worked
//}

/**
 * 위 workedMinutes 함수 코드 줄이기
 */
fun Shift.workedMinutes(): Long?{
    val e = end?: return null
    val total = Duration.between(start, e).toMinutes();
    return (total - breakMinutes).coerceAtLeast(0)
}

fun pay(shift: Shift, hourlyWage: Int, rule: TimeUnitRule = TimeUnitRule.TEN): Long {
    val minutes = shift.workedMinutes()?.roundDown(rule) ?: 0
    return minutes * hourlyWage / 60
}

fun main() {
    val today = Shift(
        start = LocalDateTime.of(2026, 12, 2, 8, 57),
        end = LocalDateTime.of(2026, 12, 2, 15, 34),
        breakMinutes = 30,
    )

    println(pay(today, 10500))
    println(pay(today, 10500, TimeUnitRule.ONE))
    println(pay(today, 10500, TimeUnitRule.THIRTY))
    println(pay(today.copy(end = null), 10500))
    println(pay(Shift(today.start, today.start.plusMinutes(20), 30), 10_500))
}