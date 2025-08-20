package com.example.academy.acad.models

import com.example.academy.common.auxmodels.UIDate
import com.example.academy.common.idtypes.UserID
import com.example.academy.acad.idtypes.AcadCurriculumID
import com.example.academy.acad.idtypes.AcadStudentSemTranscriptID
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.index.Indexed
import org.springframework.data.mongodb.core.mapping.Document

@Document("acadStudent")
data class AcadStudent(
    @Id val id: UserID,
    val name: String,
    @Indexed val latestCurriculumID: AcadCurriculumID,
    val pastCurriculumIDs: List<AcadCurriculumID> = listOf(),
    val latestRollNo: String,
    val pastRollNos: List<String> = listOf(),
    val studentSemTranscriptIDs: List<AcadStudentSemTranscriptID> = listOf(),
    val acceptedSemesterPlans: List<StudentSemesterPlan> = listOf(),
    val cgpa: Float = 0.0f
)
