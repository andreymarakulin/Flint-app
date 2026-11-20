package ru.andmar.flint.features.security.domain.usecase

import ru.andmar.flint.features.account.data.repository.AccountRepository
import ru.andmar.flint.features.settings.data.repository.SettingsRepository
import ru.andmar.flint.features.settings.model.SettingsDetails

class ChangeSecurityPinCodeUseCase(private val accountRepository: AccountRepository) {

    suspend fun createSecurityPinCode(securityPinCode: String) = runCatching {
        accountRepository.updatePinCode(securityPinCode)
    }

    suspend fun getSecurityPinCode(): String {
        return accountRepository.getUserItemOnce().securityPinCode
    }
}