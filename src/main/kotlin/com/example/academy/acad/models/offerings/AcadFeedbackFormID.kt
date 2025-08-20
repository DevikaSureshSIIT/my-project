package com.example.academy.acad.models.offering

import com.example.academy.common.idtypes.ERPID
import com.fasterxml.jackson.annotation.JsonProperty

class AcadFeedbackFormID internal constructor(
    @JsonProperty("type")
    override val type: String,

    @JsonProperty("uuid")
    override val uuid: String = ERPID.generateUUID()
) : ERPID(type, uuid) {

    companion object {
        fun create(): AcadFeedbackFormID {
            return AcadFeedbackFormID(type = AcadFeedbackFormID::class.simpleName ?: "AcadFeedbackFormID")
        }
    }
}
