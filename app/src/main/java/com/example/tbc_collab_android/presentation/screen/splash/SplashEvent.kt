package com.example.tbc_collab_android.presentation.screen.splash

sealed class SplashEvent {
    data object CheckSession : SplashEvent()
    data object OnStopSplash : SplashEvent()
}