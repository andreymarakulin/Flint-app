package ru.andmar.flint.features.account.domain.usecase

import ru.andmar.flint.features.account.data.repository.AccountRepository
import ru.andmar.flint.features.account.domain.model.AuthDetails

class EditPasswordUseCase(private val accountRepository: AccountRepository) {

    suspend fun editPassword(password: String, authDetails: AuthDetails) = runCatching {
        accountRepository.updatePassword(password, authDetails)
    }
}