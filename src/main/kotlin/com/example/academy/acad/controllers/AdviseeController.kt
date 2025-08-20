package com.example.academy.acad.controllers

import com.example.academy.acad.idtypes.StudentSemesterPlanID
import com.example.academy.acad.models.AcadAdvisee
import com.example.academy.acad.models.AcadStudent
import com.example.academy.acad.models.Remark
import com.example.academy.acad.models.StudentSemesterPlan
import com.example.academy.acad.models.StudentSemesterPlanStatus
import com.example.academy.acad.models.offering.AcadOfferedCourse
import com.example.academy.acad.services.AdviseeService
import com.example.academy.common.idtypes.UserID
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/MENUPATH")
class AdviseeController @Autowired constructor(
    private val adviseeService: AdviseeService
) {



    data class FacultyRequest(val userID: UserID)

    data class SubmitFADecisionRequest(
        val studentSemesterPlanID: StudentSemesterPlanID,
        val status: StudentSemesterPlanStatus,
        val remark: Remark?
    )
    /**
     * Get all advisees of the faculty and return their AcadStudent details.
     * Input: POST body { userID: { type, uuid } }
     */
    @PostMapping("/getadviseedetails")
    fun getAdviseeDetails(@RequestBody request: FacultyRequest): ResponseEntity<List<AcadStudent>> {
        val students = adviseeService.getAdviseesOfFaculty(request.userID)
        return ResponseEntity.ok(students)
    }
    /**
     * Get Offered Course details.
     * */
    @GetMapping("/getofferedcourses")
    fun getOfferedCourses(): ResponseEntity<List<AcadOfferedCourse>> {
        val courses = adviseeService.getAllOfferedCourses()
        return ResponseEntity.ok(courses)
    }

    /**
     * Submit FA Decision: update StudentSemesterPlan status & remark.
     * Body example:
     * {
     *  "studentSemesterPlanID": { "type": "...", "uuid": "..." },
     *  "status": "ACCEPTED",
     *  "remark": { "who": "...", "what": "...", "date": { "year":..., "month":..., "day":... } }
     * }
     */
    @PostMapping("/submitfadecision")
    fun submitFADecision(@RequestBody request: SubmitFADecisionRequest): ResponseEntity<Any> {
        val updated = adviseeService.submitFADecision(
            request.studentSemesterPlanID,
            request.status,
            request.remark
        )
        return if (updated != null) ResponseEntity.ok(updated)
        else ResponseEntity.badRequest().body(mapOf("message" to "Unable to update plan. Check plan ID or status transition."))
    }




}
