package com.example.tbc_collab_android.presentation.screen.home

import android.os.Bundle
import androidx.core.view.isVisible
import com.example.tbc_collab_android.presentation.screen.home.adapter.UpcomingEventsAdapter
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tbc_collab_android.databinding.FragmentHomeBinding
import com.example.tbc_collab_android.presentation.common.BaseFragment
import com.example.tbc_collab_android.presentation.extensions.collectWithLifecycle
import com.example.tbc_collab_android.presentation.extensions.showSnackBar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment :
    BaseFragment<FragmentHomeBinding>(FragmentHomeBinding::inflate) {
    private val viewModel: EventsViewModel by viewModels()
    private val upcomingEventsAdapter by lazy {
        UpcomingEventsAdapter()
    }

    private fun setupRecycler() {
        binding.eventsCardRecycler.apply {
            adapter = upcomingEventsAdapter
            layoutManager = LinearLayoutManager(requireContext())
            isNestedScrollingEnabled = false
        }
    }

    override fun listeners() {
        //...
    }

    override fun observes() {
        setupRecycler()
        viewModel.onEvent(HomeEvent.LoadHome)
        collectWithLifecycle {
            with(binding) {
                launch {
                    viewModel.state.collect { state ->
                        progressBar.isVisible = state.isLoading
                        upcomingEventsAdapter.submitList(state.upcomingEvents)
                    }
                }
                launch {
                    viewModel.sideEffect.collect { effect ->
                        when (effect) {
                            is HomeSideEffect.NavigateToEventDetails -> {
                                parentFragmentManager.setFragmentResult(
                                    EVENT_RESULT_KEY,
                                    Bundle().apply {
                                        putInt(EVENT_ID_KEY, effect.eventId)
                                    }
                                )
                                //findNavController()...
                            }

                            is HomeSideEffect.ShowError -> root.showSnackBar(
                                effect.message.getString(requireContext())
                            )
                        }
                    }
                }
            }
        }
    }
    companion object{
        const val EVENT_RESULT_KEY = "event_result"
        const val EVENT_ID_KEY = "event_id"
    }
}