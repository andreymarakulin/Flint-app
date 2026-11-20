package ru.andmar.flint.features.security.domain.usecase

import ru.andmar.flint.features.account.data.repository.AccountRepository
import ru.andmar.flint.features.settings.domain.UserDetails
import ru.andmar.flint.features.settings.model.SettingsDetails

class SecurityUseCase(private val accountRepository: AccountRepository) {

    suspend fun updatePinCode(pinCode: String) = runCatching {
        accountRepository.updatePinCode(pinCode)
    }

    suspend fun getUserDetails(): UserDetails {
        return accountRepository.getUserItemOnce()
    }
}