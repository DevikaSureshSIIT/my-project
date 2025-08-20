package com.example.academy.acad.idtypes

import com.fasterxml.jackson.annotation.JsonProperty
import com.example.academy.common.idtypes.ERPID

class AcadStudentSemTranscriptID internal constructor(
    @JsonProperty("type")
    override val type: String,

    @JsonProperty("uuid")
    override val uuid: String = ERPID.generateUUID()
) : ERPID(type, uuid) {

    companion object {
        fun create(): AcadStudentSemTranscriptID {
            return AcadStudentSemTranscriptID(type = AcadStudentSemTranscriptID::class.simpleName ?: "AcadStudentSemTranscriptID")
        }
    }
}
