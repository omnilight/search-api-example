package com.neviswealth.search.domain.client

import java.time.OffsetDateTime
import java.util.UUID

data class Client(
    val id: UUID,
    val firstName: String,
    val lastName: String,
    val email: String,
    val status: ClientStatus,
    val description: String?,
    val socialLinks: List<String>,
    val createdAt: OffsetDateTime,
)

/** Client lifecycle: a prospect has not started working with us yet. */
enum class ClientStatus {
    PROSPECT,
    ACTIVE,
    ;

    val wireValue: String get() = name.lowercase()

    companion object {
        fun fromWire(value: String): ClientStatus = valueOf(value.uppercase())
    }
}

class ClientAlreadyExistsException(
    val email: String,
) : RuntimeException("Email '$email' is already registered")

class ClientNotFoundException(
    val clientId: UUID,
) : RuntimeException("Client $clientId not found")
