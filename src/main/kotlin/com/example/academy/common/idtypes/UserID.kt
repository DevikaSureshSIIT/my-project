package com.example.academy.common.idtypes

import com.fasterxml.jackson.annotation.JsonProperty
import org.springframework.data.mongodb.core.mapping.Field

/**
 * Public constructor so Jackson can deserialize. JSON keys are "type"/"uuid".
 * Mongo uses unique names user_type/user_uuid.
 */
class UserID(
    @JsonProperty("type")
    @Field("user_type")
    override val type: String,

    @JsonProperty("uuid")
    @Field("user_uuid")
    override val uuid: String = ERPID.generateUUID()
) : ERPID(type, uuid) {

    companion object {
        fun create(): UserID {
            return UserID(type = UserID::class.simpleName ?: "UserID")
        }
    }
}
