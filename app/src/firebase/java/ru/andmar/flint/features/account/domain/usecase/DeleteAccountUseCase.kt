package ru.andmar.flint.features.account.domain.usecase

import ru.andmar.flint.features.account.data.repository.AccountRepository
import ru.andmar.flint.features.account.domain.model.AuthDetails

class DeleteAccountUseCase(private val accountRepository: AccountRepository) {

    suspend fun deleteAccount(authDetails: AuthDetails) = runCatching {
        accountRepository.deleteAccount(authDetails)
    }
}