package com.example.floorball_game_tracker.screens.home

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.findNavController
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.databinding.FragmentHomeBinding
import timber.log.Timber

class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding

    private val viewModel: GameOverviewViewModel by viewModels {
        // Get an instance of the appContext to setup the database
        val appContext = requireActivity().application
        // use a factory to pass the database reference to the viewModel
        GameOverviewViewModelFactory(appContext)
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Timber.i("onAttach Context", tag)
    }

    override fun onAttach(activity: Activity) {
        super.onAttach(activity)
        Timber.i("onAttach Activity", tag)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Timber.i("onCreate", tag)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Timber.i("onCreateView", tag)
        // Inflate the layout for this fragment
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_home, container, false)

        binding.apply {
            viewModel = this@HomeFragment.viewModel
            lifecycleOwner = this@HomeFragment.viewLifecycleOwner // GameFragment is ViewLifecycleOwner
            newGameFab?.setOnClickListener {
                it.findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToAddGameFragment())
            }
        }
        binding.gamesList?.adapter = GameAdapter(
            GamesListener {
                viewModel.displaySelectedGame(it)
            }
        )
        viewModel.navigateSelectedGame.observe(viewLifecycleOwner) {
            if (it != null) {
                view?.findNavController()?.navigate(HomeFragmentDirections.actionHomeFragmentToGameFragment(it))
                viewModel.displaySelectedGameComplete()
            }
        }
        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        Timber.i("onActivityCreated", tag)
    }

    override fun onStart() {
        super.onStart()
        Timber.i("onStart", tag)
    }

    override fun onResume() {
        super.onResume()
        Timber.i("onResume", tag)
    }

    override fun onPause() {
        super.onPause()
        Timber.i("onPause", tag)
    }

    override fun onStop() {
        super.onStop()
        Timber.i("onStop", tag)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Timber.i("onDestroyView", tag)
    }

    override fun onDestroy() {
        super.onDestroy()
        Timber.i("onDestroy")
    }

    override fun onDetach() {
        super.onDetach()
        Timber.i("onDetach")
    }
}
