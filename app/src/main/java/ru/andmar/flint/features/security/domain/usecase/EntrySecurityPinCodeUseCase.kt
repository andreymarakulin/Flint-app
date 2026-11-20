package ru.andmar.flint.features.security.domain.usecase

import ru.andmar.flint.features.account.data.repository.AccountRepository

class EntrySecurityPinCodeUseCase(private val accountRepository: AccountRepository) {

    suspend fun getSecurityPinCode(): String {
        return accountRepository.getUserItemOnce().securityPinCode
    }
}