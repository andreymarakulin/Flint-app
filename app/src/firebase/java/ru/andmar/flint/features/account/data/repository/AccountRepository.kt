package ru.andmar.flint.features.account.data.repository

import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.andmar.flint.core.data.DefaultAuthClient
import ru.andmar.flint.core.data.DefaultFirestoreClient
import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.account.data.model.AuthItem
import ru.andmar.flint.features.account.data.toAuthItem
import ru.andmar.flint.features.account.data.toUserDetails
import ru.andmar.flint.features.account.domain.model.AuthDetails
import ru.andmar.flint.features.settings.data.toSettingsDetails
import ru.andmar.flint.features.settings.domain.UserDetails
import ru.andmar.flint.features.settings.model.SettingsDetails

class AccountRepository(
    private val authClient: DefaultAuthClient,
    private val firestoreClient: DefaultFirestoreClient
) {

    fun isAuth(): Boolean {
        return authClient.getCurrentUser() != null
    }

    fun getCurrentUser(): FirebaseUser? =
        authClient.getCurrentUser()

    fun getAuthState(): Flow<FlintActions> =
        authClient.getAuthState()

    suspend fun signIn(authDetails: AuthDetails) = authClient.signIn(authDetails.toAuthItem())

    suspend fun signUp(authDetails: AuthDetails) = authClient.createUser(authDetails.toAuthItem())

    suspend fun updateEmail(email: String, authDetails: AuthDetails) = authClient.updateEmail(email,authDetails.toAuthItem())
    suspend fun updatePassword(password: String, authDetails: AuthDetails) = authClient.updateEmail(password,authDetails.toAuthItem())

    suspend fun signOut() = authClient.signOut()

    suspend fun deleteAccount(authDetails: AuthDetails) = authClient.deleteAccount(authDetails.toAuthItem())
    suspend fun createUser() = firestoreClient.setUserItem()

    fun getUser(): Flow<UserDetails> = firestoreClient.getUserItem().map { userItem ->
        userItem.toUserDetails()
    }

    suspend fun updatePinCode(pinCode: String) = firestoreClient.updatePinCode(pinCode)
    suspend fun getUserItemOnce(): UserDetails =
        firestoreClient
            .getUserItemOnce()
            .toUserDetails()
}