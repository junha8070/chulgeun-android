package com.xlntsmmr.chulgeundojang.payroll

enum class TimeUnitRule(val minutes: Int){
    ONE(1),TEN(10), THIRTY(30), HOUR(60),
}

/** 확장 함수
 * 375분 들어오고 10분 단위면 375L.roundDown(TimeUnitRule.TEN)으로 호출할것이고
 * 375/10*10으로 계산하고 370분으로 10분단위로 처리
 */
fun Long.roundDown(rule: TimeUnitRule): Long = this / rule.minutes * rule.minutes

fun TimeUnitRule.label(): String = when(this){
    TimeUnitRule.ONE -> "1분"
    TimeUnitRule.TEN -> "10분"
    TimeUnitRule.THIRTY -> "30분"
    TimeUnitRule.HOUR -> "1시간"
}