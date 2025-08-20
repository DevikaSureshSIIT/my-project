package com.example.academy.acad.services

import com.example.academy.acad.models.AcadAdvisee
import com.example.academy.acad.models.AcadStudent
import com.example.academy.acad.models.StudentSemesterPlan
import com.example.academy.acad.models.offering.AcadOfferedCourse
import com.example.academy.acad.repositories.AdviseeRepository
import com.example.academy.acad.repositories.AcadOfferedCourseRepository
import com.example.academy.acad.repositories.StudentRepository
import com.example.academy.acad.repositories.StudentSemesterPlanRepository
import com.example.academy.common.idtypes.UserID
import org.springframework.stereotype.Service
import java.util.*

@Service
class AdviseeService(
    private val adviseeRepository: AdviseeRepository,
    private val studentRepository: StudentRepository,
    private val offeredCourseRepository: AcadOfferedCourseRepository,
    private val studentSemesterPlanRepository: StudentSemesterPlanRepository
) {

    /**
     * Get all advisees for a faculty and return their AcadStudent objects.
     */
    fun getAdviseesOfFaculty(facultyID: UserID): List<AcadStudent> {
        val advisees: List<AcadAdvisee> = adviseeRepository.findByFacultyID(facultyID)
        val studentIDs = advisees.map { it.studentID }
        if (studentIDs.isEmpty()) return listOf()
        return studentRepository.findAllById(studentIDs)
    }

    /**
     * Return all offered courses
     */
    fun getAllOfferedCourses(): List<AcadOfferedCourse> {
        return offeredCourseRepository.findAll()
    }

    /**
     * Submit FA decision for a StudentSemesterPlan.
     * We fetch the plan by ID, check current state, and update status & remark.
     */
    fun submitFADecision(planId: com.example.academy.acad.idtypes.StudentSemesterPlanID,
                         newStatus: com.example.academy.acad.models.StudentSemesterPlanStatus,
                         remark: com.example.academy.acad.models.Remark?): StudentSemesterPlan? {

        val opt = studentSemesterPlanRepository.findById(planId)
        if (!opt.isPresent) return null
        val plan = opt.get()

        // Only allow transitioning WAITFORAPPROVAL -> ACCEPTED/REJECTED
        val allowed = when (plan.status) {
            com.example.academy.acad.models.StudentSemesterPlanStatus.WAITFORAPPROVAL,
            com.example.academy.acad.models.StudentSemesterPlanStatus.SUBMITTED -> true
            else -> false
        }

        if (!allowed) return null

        val updated = plan.copy(status = newStatus, remark = remark)
        return studentSemesterPlanRepository.save(updated)
    }


    fun saveAdvisee(a: AcadAdvisee): AcadAdvisee = adviseeRepository.save(a)
    fun saveStudent(s: AcadStudent): AcadStudent = studentRepository.save(s)
    fun saveOfferedCourse(c: AcadOfferedCourse) = offeredCourseRepository.save(c)
    fun saveStudentPlan(p: StudentSemesterPlan) = studentSemesterPlanRepository.save(p)
}
