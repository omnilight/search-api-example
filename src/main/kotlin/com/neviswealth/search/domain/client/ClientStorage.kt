package com.neviswealth.search.domain.client

import java.util.UUID

interface ClientStorage {
    fun create(
        firstName: String,
        lastName: String,
        email: String,
        description: String?,
        socialLinks: List<String>,
        status: ClientStatus,
    ): Client

    fun findById(id: UUID): Client?

    fun updateStatus(
        id: UUID,
        status: ClientStatus,
    ): Client?
}
