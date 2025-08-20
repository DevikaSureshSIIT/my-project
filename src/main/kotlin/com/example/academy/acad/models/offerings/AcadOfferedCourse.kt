package com.example.academy.acad.models.offering

import com.example.academy.common.idtypes.UserID
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("acadOfferedCourse")
data class AcadOfferedCourse(
    @Id val courseID: AcadCourseID,
    val courseView: AcadApprovedCourseView,
    val classSlotNames: List<String> = listOf(),
    val examSlotName: String = "",
    val seatForDept: UInt = 0u,
    val currentAllotmentForDept: UInt = 0u,
    val seatForOthers: UInt = 0u,
    val currentAllotmentForOthers: UInt = 0u,
    val offeringDeptShortCode: String = "",
    val primaryInstructorID: UserID,
    val otherInstructorIDs: List<UserID> = listOf(),
    val allocationScheme: AcadCourseAllocationScheme,
    val feedbackformID: AcadFeedbackFormID,
    val offeringStatus: AcadOfferingStatus
)

enum class AcadOfferingStatus {
    SUBMITTED,
    OFFERED,
    CANCELLED
}
