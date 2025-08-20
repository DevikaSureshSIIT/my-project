package com.example.academy.acad.repositories

import com.example.academy.acad.models.offering.AcadOfferedCourse
import org.springframework.data.mongodb.repository.MongoRepository

interface AcadOfferedCourseRepository : MongoRepository<AcadOfferedCourse, Any> {

}
