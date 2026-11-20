package ru.andmar.flint.features.shop.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.andmar.flint.features.account.data.repository.AccountRepository
import ru.andmar.flint.features.settings.domain.UserDetails

class GetUserDetailsUseCase(private val accountRepository: AccountRepository) {

    fun getUserDetails(): Flow<UserDetails> {
        return accountRepository.getUser()
    }
}