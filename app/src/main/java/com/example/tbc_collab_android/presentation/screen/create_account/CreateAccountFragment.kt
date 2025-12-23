package com.example.tbc_collab_android.presentation.screen.create_account

import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.tbc_collab_android.databinding.FragmentCreateAccountBinding
import com.example.tbc_collab_android.presentation.common.BaseFragment
import com.example.tbc_collab_android.presentation.extensions.collectWithLifecycle
import com.example.tbc_collab_android.presentation.extensions.showSnackBar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CreateAccountFragment :
    BaseFragment<FragmentCreateAccountBinding>(
        FragmentCreateAccountBinding::inflate
    ) {
    private val viewModel: CreateAccountViewModel by viewModels()
    override fun listeners() = with(binding) {
        createAccButton.setOnClickListener {
            val email = emailEt.text.toString()
            val password = passwordEt.text.toString()
            val firstName = firstNameEt.text.toString()
            val lastName = lastNameEt.text.toString()
            val phoneNumber = phoneNumberEt.text.toString()
            val department = "kako"//departmentDropdown.text.toString()
            val password2 = confirmPasswordEt.text.toString()
            val agreeToTerms = agreeToTerms.isChecked
            val isDepartmentSelected = true//departmentDropdown.text.toString().isNotEmpty()
            viewModel.onEvent(
                CreateAccountEvent.OnCreateAccountClick(email, password,firstName,lastName,phoneNumber,department,password2,agreeToTerms,isDepartmentSelected,isPhoneNumberChecked = true)
            )
        }

        signUpClickableTextview.setOnClickListener {
            viewModel.onEvent(
                CreateAccountEvent.OnSignInClick
            )
        }

        otpButton.setOnClickListener {
            val number = phoneNumberEt.text.toString()
            viewModel.onEvent(CreateAccountEvent.OnSendOtpClick(number))
        }
    }

    override fun observes() {
        collectWithLifecycle {
            with(binding) {
                launch {
                    viewModel.state.collect { state ->
                        progressBar.isVisible = state.isLoading
                    }
                }
                launch {
                    viewModel.sideEffect.collect { effect ->
                        when (effect) {
                            CreateAccountSideEffect.NavigateToSignIn -> {
                                findNavController().navigate(CreateAccountFragmentDirections.actionCreateAccountFragmentToSignInAccountFragment())
                            }
                            is CreateAccountSideEffect.ShowError -> root.showSnackBar(
                                effect.message.getString(
                                    requireContext()
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}
