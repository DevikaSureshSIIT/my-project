package com.example.academy.common.idtypes

import com.fasterxml.jackson.annotation.JsonProperty
import org.springframework.data.mongodb.core.mapping.Field
import java.util.UUID

/**
 * Base ID type. JSON uses "type"/"uuid". MongoDB stores them with unique names to avoid collisions.
 */
abstract class ERPID(
    @JsonProperty("type")
    @Field("erp_type")
    open val type: String,

    @JsonProperty("uuid")
    @Field("erp_uuid")
    open val uuid: String = generateUUID()
) {
    fun equals(other: ERPID): Boolean = this.type == other.type && this.uuid == other.uuid

    companion object {
        fun generateUUID(): String = UUID.randomUUID().toString()
        fun emptyID(): ERPID = object : ERPID("", "") {}
    }
}
