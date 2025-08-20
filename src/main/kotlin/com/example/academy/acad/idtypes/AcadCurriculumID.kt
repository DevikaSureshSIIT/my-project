package com.example.academy.acad.idtypes

import com.fasterxml.jackson.annotation.JsonProperty
import com.example.academy.common.idtypes.ERPID

class AcadCurriculumID internal constructor(
    @JsonProperty("type")
    override val type: String,

    @JsonProperty("uuid")
    override val uuid: String = ERPID.generateUUID()
) : ERPID(type, uuid) {

    companion object {
        fun create(): AcadCurriculumID {
            return AcadCurriculumID(type = AcadCurriculumID::class.simpleName ?: "AcadCurriculumID")
        }
    }
}
