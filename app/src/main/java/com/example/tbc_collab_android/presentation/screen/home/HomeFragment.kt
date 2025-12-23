package com.example.tbc_collab_android.presentation.screen.home

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.tbc_collab_android.R
import com.example.tbc_collab_android.databinding.FragmentHomeBinding
import com.example.tbc_collab_android.presentation.common.BaseFragment
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {
    override fun listeners() {
     //...
    }

    override fun observes() {
    //...
    }

}