package com.example.academy.acad.models.offering

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.index.Indexed
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "courseAllocationSchemes")
data class AcadCourseAllocationScheme(
    @Id val id: AcadCourseAllocationSchemeID,
    @Indexed(unique = true) val code: String,
    val label: String,
    val description: String? = null
)

data class AcadCourseAllocationSchemeID(
    val type: String,
    val uuid: String
)
