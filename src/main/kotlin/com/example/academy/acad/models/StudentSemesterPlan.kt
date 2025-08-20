package com.example.academy.acad.models

import com.example.academy.acad.idtypes.StudentSemesterPlanID
import com.example.academy.common.auxmodels.UIDate
import com.example.academy.common.idtypes.UserID
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.index.Indexed
import org.springframework.data.mongodb.core.mapping.Document

@Document("acadStudentSemesterPlan")
data class StudentSemesterPlan(
    @Id val id: StudentSemesterPlanID,
    @Indexed val studentID: UserID,
    val status: StudentSemesterPlanStatus,
    val submitDate: UIDate,
    val catCreditPlans: List<AcadCatCreditPlan> = listOf(),
    val safePlan: Boolean = true,
    val remark: Remark? = null
)

enum class StudentSemesterPlanStatus {
    SUBMITTED,
    WAITFORAPPROVAL,
    ACCEPTED,
    REJECTED
}
