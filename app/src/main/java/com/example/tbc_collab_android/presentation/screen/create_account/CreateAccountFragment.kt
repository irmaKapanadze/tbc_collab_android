package com.example.tbc_collab_android.presentation.screen.create_account

import android.os.Bundle
import android.view.View
import androidx.appcompat.widget.AppCompatEditText
import androidx.fragment.app.viewModels
import com.example.tbc_collab_android.databinding.FragmentCreateAccountBinding
import com.example.tbc_collab_android.presentation.common.BaseFragment
import com.example.tbc_collab_android.presentation.extensions.collectWithLifecycle
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import androidx.navigation.fragment.findNavController
import com.example.tbc_collab_android.presentation.extensions.setVisible
import com.example.tbc_collab_android.presentation.extensions.showSnackBar
import com.example.tbc_collab_android.presentation.screen.create_account.adapter.DepartmentAdapter
import com.example.tbc_collab_android.presentation.screen.create_account.model.DepartmentUi

@AndroidEntryPoint
class CreateAccountFragment :
    BaseFragment<FragmentCreateAccountBinding>(
        FragmentCreateAccountBinding::inflate
    ) {
    private val viewModel: CreateAccountViewModel by viewModels()
    private lateinit var otpCells: List<AppCompatEditText>
    private val departmentAdapter by lazy(LazyThreadSafetyMode.NONE) {
        DepartmentAdapter(
            binding.departmentDropdown.context,
            mutableListOf()
        )
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.departmentDropdown.setAdapter(departmentAdapter)
        viewModel.onEvent(CreateAccountEvent.LoadDepartments)
        viewModel.onEvent(CreateAccountEvent.LoadDepartments)
        setupListeners()
        setup()
    }

    override fun setup() = with(binding) {
        otpCells = listOf(
            cell1, cell2, cell3, cell4, cell5, cell6
        )
        setupOtpInputs()
    }
    override fun listeners() = with(binding) {
        otpButton.setOnClickListener {
            viewModel.onEvent(
                CreateAccountEvent.OnSendOtpClick(
                    phoneNumberEt.text.toString()
                )
            )
        }
        resendCode.setOnClickListener {
            viewModel.onEvent(CreateAccountEvent.OnOtpChanged(""))
            viewModel.onEvent(
                CreateAccountEvent.OnSendOtpClick(
                    phoneNumberEt.text.toString()
                )
            )
        }
        val email = emailEt.text.toString()
        val password = passwordEt.text.toString()
        val name = firstNameEt.text.toString()
        val lastName = lastNameEt.text.toString()
        val phoneNumber = phoneNumberEt.text.toString()
        val department = departmentDropdown.text.toString()
        val password2 = confirmPasswordEt.text.toString()
        val agreeToTerms = agreeToTerms.isChecked
        val otpCode = getOtpCode()
        createAccButton.setOnClickListener {
            viewModel.onEvent(
                CreateAccountEvent.OnCreateAccountClick(
                    email = email,
                    password = password,
                    password2 = password2,
                    firstName = name,
                    lastName = lastName,
                    phoneNumber = phoneNumber,
                    department = department,
                    agreeToTerms = agreeToTerms,
                    otpCode = otpCode
                )
            )
        }
        signUpClickableTextview.setOnClickListener {
            viewModel.onEvent(CreateAccountEvent.OnSignInClick)
        }
    }

    override fun observes()=with(binding) {
        collectWithLifecycle {
            launch {
                viewModel.state.collect { state ->
                    progressBar.setVisible(state.isLoading)
                    departmentAdapter.submitList(state.departments)
                }
            }

            launch {
                viewModel.sideEffect.collect { effect ->
                    when(effect){
                        CreateAccountSideEffect.NavigateToSignIn -> findNavController().navigate(
                            CreateAccountFragmentDirections.actionCreateAccountFragmentToSignInAccountFragment()
                        )
                        is CreateAccountSideEffect.ShowError -> root.showSnackBar(effect.message.getString(
                            requireContext()
                        ))
                    }
                }
            }
        }
    }

    private fun getOtpCode(): String = with(binding) {
        buildString {
            append(cell1.text)
            append(cell2.text)
            append(cell3.text)
            append(cell4.text)
            append(cell5.text)
            append(cell6.text)
        }
    }
    private fun setupOtpInputs() {
        otpCells.forEachIndexed { index, editText ->

            editText.addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1 && index < otpCells.lastIndex) {
                        otpCells[index + 1].requestFocus()
                    }

                    viewModel.onEvent(
                        CreateAccountEvent.OnOtpChanged(getOtpCode())
                    )
                }

                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            })

            editText.setOnKeyListener { _, keyCode, event ->
                if (
                    keyCode == KeyEvent.KEYCODE_DEL &&
                    event.action == KeyEvent.ACTION_DOWN &&
                    editText.text.isNullOrEmpty() &&
                    index > 0
                ) {
                    otpCells[index - 1].requestFocus()
                    otpCells[index - 1].setSelection(
                        otpCells[index - 1].text?.length?:0
                    )
                    true
                } else {
                    false
                }
            }
        }
    }
    private fun setupListeners() {
        binding.departmentDropdown.setOnItemClickListener { parent, _, position, _ ->
            val selected =
                parent.getItemAtPosition(position) as DepartmentUi

            viewModel.onEvent(
                CreateAccountEvent.OnDepartmentSelected(selected)
            )
        }
    }

}


