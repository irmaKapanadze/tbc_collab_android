package com.example.tbc_collab_android.domain.use_case

import com.example.tbc_collab_android.domain.common.Resource
import com.example.tbc_collab_android.domain.common.ResourceError
import com.example.tbc_collab_android.domain.common.SignInValidationError
import com.example.tbc_collab_android.domain.model.create_account.CreateAccountRequest
import com.example.tbc_collab_android.domain.model.create_account.CreateAccountResponse
import com.example.tbc_collab_android.domain.repository.CreateAccountRepository
import com.example.tbc_collab_android.domain.util.isValidEmail
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject

class CreateAccountUseCase @Inject constructor(
    private val createAccountRepository: CreateAccountRepository,
) {
    operator fun invoke(
        //  firstName:String,
        //  lastName:String,
        email: String,
        //  phoneNumber:String,
        //  department:String,
        password: String,
    ): Flow<Resource<CreateAccountResponse, ResourceError>> {
        if (email.isBlank()) {
            return flowOf(
                Resource.Error(SignInValidationError.EMAIL_EMPTY)
            )
        }
        if (password.isBlank()) {
            return flowOf(
                Resource.Error(SignInValidationError.PASSWORD_EMPTY)
            )
        }
        if (!email.isValidEmail()) {
            return flowOf(
                Resource.Error(SignInValidationError.EMAIL_WRONG_FORMAT)
            )
        }
        return createAccountRepository.register(
            CreateAccountRequest(
                email,
                password
            )
        )
    }
}