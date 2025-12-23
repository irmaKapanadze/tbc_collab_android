package com.example.tbc_collab_android.presentation.screen.splash

sealed class SplashSideEffect {
    data object NavigateToLogin : SplashSideEffect()
    data object NavigateToMain : SplashSideEffect()
}
