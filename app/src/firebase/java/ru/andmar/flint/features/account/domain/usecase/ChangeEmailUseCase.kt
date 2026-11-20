package ru.andmar.flint.features.account.domain.usecase

import ru.andmar.flint.features.account.data.repository.AccountRepository
import ru.andmar.flint.features.account.domain.model.AuthDetails

class ChangeEmailUseCase(private val accountRepository: AccountRepository) {

    suspend fun changeEmail(email: String, authDetails: AuthDetails) = runCatching {
        accountRepository.updateEmail(email, authDetails)
    }
}