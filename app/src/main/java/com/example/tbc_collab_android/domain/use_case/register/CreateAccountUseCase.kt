package com.example.tbc_collab_android.domain.use_case.register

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
        email: String,
        password: String,
        firstName:String,
        lastName:String,
        phoneNumber:String,
        department:String,
        password2:String,
        agreeToTerms:Boolean,
        isDepartmentSelected:Boolean,
        isPhoneNumberChecked:Boolean
    ): Flow<Resource<CreateAccountResponse, ResourceError>> {
        if(firstName.isBlank()||lastName.isBlank()||email.isBlank()||password.isBlank()||phoneNumber.isBlank()||!agreeToTerms||!isDepartmentSelected||!isPhoneNumberChecked) {
            return flowOf(
                Resource.Error(SignInValidationError.EMPTY_FIELDS)
            )
        }
        if (!email.isValidEmail()) {
            return flowOf(
                Resource.Error(SignInValidationError.EMAIL_WRONG_FORMAT)
            )
        }
        if(password!=password2){
            return flowOf(
                Resource.Error(SignInValidationError.PASSWORD1_NOT_EQUAL_PASSWORD2)
            )
        }
        return createAccountRepository.register(
            CreateAccountRequest(
                email,
                password,
                firstName,
                lastName,
                phoneNumber,
                department
            )
        )
    }
}