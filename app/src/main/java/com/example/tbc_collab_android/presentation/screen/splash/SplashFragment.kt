package com.example.tbc_collab_android.presentation.screen.splash

import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.tbc_collab_android.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint
import com.example.tbc_collab_android.databinding.FragmentSplashBinding
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashFragment :
    BaseFragment<FragmentSplashBinding>(FragmentSplashBinding::inflate) {

    private val viewModel: SplashViewModel by viewModels()
    override fun onResume() {
        super.onResume()
        viewModel.onEvent(SplashEvent.CheckSession)
    }

    override fun listeners() {
        //....
    }

    override fun observes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.sideEffect.collect { effect ->
                when (effect) {
                    SplashSideEffect.NavigateToMain ->
                        findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToContainerFragment())

                    SplashSideEffect.NavigateToLogin ->
                        findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToSignInAccountFragment())
                }
            }
        }
    }

    override fun setup() {
        //...
    }

    override fun onPause() {
        super.onPause()
        viewModel.onEvent(SplashEvent.OnStopSplash)
    }
}








