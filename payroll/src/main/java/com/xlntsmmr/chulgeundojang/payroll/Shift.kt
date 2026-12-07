package com.xlntsmmr.chulgeundojang.payroll

import java.time.LocalDateTime

data class Shift(
    val start: LocalDateTime,
    val end: LocalDateTime?,
    val breakMinutes: Int = 0,
)