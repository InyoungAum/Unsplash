package com.bc.unsplash.common.presentation.error

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.bc.unsplash.common.domain.error.DomainError
import com.bc.unsplash.common.presentation.R

@Composable
fun domainErrorText(error: DomainError): String = stringResource(
    when (error) {
        DomainError.Network -> R.string.error_network
        DomainError.Unknown -> R.string.error_unknown
    }
)