package com.example.tbc_collab_android.presentation.screen

import android.util.Log
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.tbc_collab_android.databinding.FragmentCreateAccountBinding
import com.example.tbc_collab_android.presentation.common.BaseFragment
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
            viewModel.onEvent(
                CreateAccountEvent.OnCreateAccountClick(email, password)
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
        viewLifecycleOwner.lifecycleScope.launch {
            with(binding) {
                viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    launch {
                        viewModel.state.collect { state ->
                            //progressBar.isVisible = state.isLoading
                            state.error?.let {

                            } ?: run {

                            }
                        }
                    }
                    launch {
                        viewModel.sideEffect.collect { effect ->
                            when (effect) {
                                CreateAccountSideEffect.NavigateToSignIn -> {
                                    /*findNavController().navigate(
                                    )*/
                                }

                                is CreateAccountSideEffect.ShowError -> root.showSnackBar(effect.message.getString(requireContext()))
                            }
                        }
                    }
                }
            }
        }
    }
}
