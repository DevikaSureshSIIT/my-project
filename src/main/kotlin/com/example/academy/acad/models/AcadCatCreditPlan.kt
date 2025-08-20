package com.example.academy.acad.models

import com.example.academy.common.idtypes.ERPID

data class AcadCatCreditPlan(
    val catShortCode: String,
    val definedCourses: List<ERPID> = listOf(),
    val otherCourses: List<ERPID> = listOf()
)
