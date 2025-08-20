package com.example.academy.acad.repositories

import com.example.academy.acad.models.AcadAdvisee
import com.example.academy.common.idtypes.UserID
import org.springframework.data.mongodb.repository.MongoRepository

interface AdviseeRepository : MongoRepository<AcadAdvisee, UserID> {
    fun findByFacultyID(facultyID: UserID): List<AcadAdvisee>
}
