package com.example.academy.acad.repositories

import com.example.academy.acad.models.AcadStudent
import com.example.academy.common.idtypes.UserID
import org.springframework.data.mongodb.repository.MongoRepository

interface StudentRepository : MongoRepository<AcadStudent, UserID>
