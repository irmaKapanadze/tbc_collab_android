package com.example.tbc_collab_android.presentation.screen.home

import android.util.Log
import androidx.core.view.isVisible
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tbc_collab_android.databinding.FragmentHomeBinding
import com.example.tbc_collab_android.presentation.common.BaseFragment
import com.example.tbc_collab_android.presentation.extensions.showSnackBar
import com.example.tbc_collab_android.presentation.screen.home.adapter.TrendingEventsAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment :
    BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {

    private val viewModel: HomeViewModel by viewModels()
    private  val trendingAdapter by lazy{
        TrendingEventsAdapter()
    }

    override fun setup() {
        setupTrendingRecycler()
        viewModel.onEvent(HomeEvent.LoadTrendingEvents)
    }

    override fun listeners() = Unit

    override fun observes() {
        observeState()
        observeSideEffects()
    }

    private fun setupTrendingRecycler() = with(binding) {
        trendingEventsRecycler.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = trendingAdapter
        }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    Log.d(
                        "HOME_FRAGMENT",
                        "State collected, list size = ${state.trendingEvents.size}"
                    )
                    trendingAdapter.submitList(state.trendingEvents)
                }
            }
        }
    }

    private fun observeSideEffects() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.sideEffect.collect { effect ->
                    when (effect) {
                        is HomeSideEffect.ShowError -> {
                            binding.root.showSnackBar(effect.message.toString())
                        }
                    }
                }
            }
        }
    }
}
