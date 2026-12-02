package com.neviswealth.search.domain.client

import jakarta.enterprise.context.ApplicationScoped
import jakarta.inject.Inject
import java.util.UUID

@ApplicationScoped
class UpdateClientStatus
    @Inject
    constructor(
        private val storage: ClientStorage,
    ) {
        fun update(
            id: UUID,
            status: ClientStatus,
        ): Client = storage.updateStatus(id, status) ?: throw ClientNotFoundException(id)
    }
