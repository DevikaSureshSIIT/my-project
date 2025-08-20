package com.example.academy.acad.models.offering

data class AcadCourseCode(val code: String = "")

data class AcadCourseRequisite(
    val preReq: List<List<AcadCourseID>> = listOf(),
    val coReq: List<AcadCourseID> = listOf(),
    val similar: List<AcadCourseID> = listOf()
) {
    fun isPreReqSat(courseIDs: List<AcadCourseID>): Boolean = preReq.any { it.all(courseIDs::contains) }
    fun isSimilar(courseIDs: List<AcadCourseID>): Boolean = courseIDs.any { similar.contains(it) }
    fun isCoReq(courseID: AcadCourseID): Boolean = coReq.contains(courseID)
}

data class AcadCourseInfo(
    val courseCode: AcadCourseCode = AcadCourseCode(""),
    val title: String = "",
    val ownerDeptShortCodes: List<String> = listOf(),
    val courseType: String = "",
    val lhoursPerWeek: UInt = 0u,
    val thoursPerWeek: UInt = 0u,
    val phoursPerWeek: UInt = 0u,
    val credits: UInt = 0u,
    val overview: String = "",
    val requisite: AcadCourseRequisite = AcadCourseRequisite()
)
