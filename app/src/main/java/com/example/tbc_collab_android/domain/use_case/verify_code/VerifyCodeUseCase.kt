package com.example.tbc_collab_android.domain.use_case.verify_code

import com.example.tbc_collab_android.domain.repository.VerifyCodeRepository
import javax.inject.Inject

class VerifyCodeUseCase @Inject constructor(
    private val repository: VerifyCodeRepository
) {
    operator fun invoke(phoneNumber: String, code: String) =
        repository.verifyCode(phoneNumber, code)
}