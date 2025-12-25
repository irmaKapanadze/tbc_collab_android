package com.example.tbc_collab_android.presentation.screen.sign_in

import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.tbc_collab_android.databinding.FragmentSignInBinding
import com.example.tbc_collab_android.presentation.common.BaseFragment
import com.example.tbc_collab_android.presentation.extensions.collectWithLifecycle
import com.example.tbc_collab_android.presentation.extensions.showSnackBar
import com.example.tbc_collab_android.presentation.screen.create_account.CreateAccountSideEffect
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import kotlin.getValue

@AndroidEntryPoint
class SignInAccountFragment : BaseFragment<FragmentSignInBinding>(
    FragmentSignInBinding::inflate
) {
    private val viewModel: SignInAccountViewModel by viewModels()
    override fun listeners() = with(binding) {
        btnSignIn.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()
            val rememberMe=checkboxRememberMe.isChecked
            viewModel.onEvent(SignInAccountEvent.OnSignInAccountClick(email, password,rememberMe))
        }
        tvBtnSignUp.setOnClickListener {
            viewModel.onEvent(SignInAccountEvent.OnSignUpClick)
        }
        tvBtnForgotPassword.setOnClickListener {
            viewModel.onEvent(SignInAccountEvent.OnForgotPasswordClick)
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
                            SignInAccountSideEffect.NavigateToCreateAccount -> {
                                findNavController().navigate(SignInAccountFragmentDirections.actionSignInAccountFragmentToCreateAccountFragment())
                            }

                            SignInAccountSideEffect.NavigateToForgotPassword -> {
                                ///...
                            }

                            SignInAccountSideEffect.NavigateToHome -> {
                                findNavController().navigate(SignInAccountFragmentDirections.actionSignInAccountFragmentToContainerFragment())
                            }

                            is SignInAccountSideEffect.ShowError -> root.showSnackBar(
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

    override fun setup() {
        //...
    }
}
