package com.example.academy.acad.repositories

import com.example.academy.acad.models.StudentSemesterPlan
import com.example.academy.acad.idtypes.StudentSemesterPlanID
import org.springframework.data.mongodb.repository.MongoRepository

interface StudentSemesterPlanRepository : MongoRepository<StudentSemesterPlan, StudentSemesterPlanID> {
    // We will use findById + save in service for updates .
}
