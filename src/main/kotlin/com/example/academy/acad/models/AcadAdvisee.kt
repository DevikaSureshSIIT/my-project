package com.example.academy.acad.models

import com.example.academy.common.idtypes.UserID
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.index.Indexed
import org.springframework.data.mongodb.core.mapping.Document

@Document("acadAdvisee")
data class AcadAdvisee(
    @Id val studentID: UserID,
    @Indexed val facultyID: UserID
)
