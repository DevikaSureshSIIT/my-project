package com.example.academy.acad.models.offering

data class AcadApprovedCourseView(
    val id: AcadCourseID,
    val info: AcadCourseInfo,
    val pseudoCourse: Boolean
)
