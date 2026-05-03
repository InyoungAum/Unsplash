package com.bc.unsplash.common.domain.error

import java.io.IOException

sealed interface DomainError {
    data object Network : DomainError
    data object Unknown : DomainError
}

fun Throwable.toDomainError(): DomainError = when (this) {
    is IOException -> DomainError.Network
    else -> DomainError.Unknown
}