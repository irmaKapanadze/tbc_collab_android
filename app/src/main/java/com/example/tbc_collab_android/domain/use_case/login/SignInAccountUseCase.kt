package com.example.tbc_collab_android.domain.use_case.login

import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.common.ResourceError
import com.example.tbc_collab_android.domain.common.SignInValidationError
import com.example.tbc_collab_android.domain.model.sign_in_account.SignInAccountRequest
import com.example.tbc_collab_android.domain.model.sign_in_account.SignInAccountResponse
import com.example.tbc_collab_android.domain.repository.SignInAccountRepository
import com.example.tbc_collab_android.domain.util.isValidEmail
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class SignInAccountUseCase @Inject constructor(
    private val signInAccountRepository: SignInAccountRepository,
) {
    operator fun invoke(
        email: String,
        password: String,
    ): Flow<Resource<SignInAccountResponse, ResourceError>> {
        /*if (email.isBlank()) {
            return flowOf(
                Resource.Error(SignInValidationError.EMAIL_EMPTY)
            )
        }
        if (password.isBlank()) {
            return flowOf(
                Resource.Error(SignInValidationError.PASSWORD_EMPTY)
            )
        }*/
        if (!email.isValidEmail()) {
            return flowOf(
                Resource.Error(SignInValidationError.EMAIL_WRONG_FORMAT)
            )
        }
        return signInAccountRepository.login(
            SignInAccountRequest(
                email,
                password
            )
        )
    }
}