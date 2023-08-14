package com.example.floorball_game_tracker.screens.home

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.Navigation
import androidx.navigation.findNavController
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.database.FloorballDatabase
import com.example.floorball_game_tracker.databinding.FragmentHomeBinding
import timber.log.Timber

class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding

    private val viewModel: GameOverviewViewModel by viewModels {
        // Get an instance of the appContext to setup the database
        val appContext = requireNotNull(this.activity).application
        val database = FloorballDatabase.getInstance(appContext).databaseGameDao
        // use a factory to pass the database reference to the viewModel
        GameOverviewViewModelFactory(database)
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Timber.i("onAttach Context")
    }

    override fun onAttach(activity: Activity) {
        super.onAttach(activity)
        Timber.i("onAttach Activity")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Timber.i("onCreate")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Timber.i("onCreateView")
        // Inflate the layout for this fragment
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_home, container, false)

        binding.apply {
            viewModel = this@HomeFragment.viewModel
            lifecycleOwner = this@HomeFragment.viewLifecycleOwner // GameFragment is ViewLifecycleOwner
            newGameFab?.setOnClickListener(Navigation.createNavigateOnClickListener(R.id.addGameFragment))
        }
        // val adapter = GameAdapter(viewModel.games.value ?: listOf()) // als er een waarde inzit geven we die mee, anders een lege lijst
        val adapter = GameAdapter(
            GamesListener {
                gameId ->
                // navigate to GameFragment
                view?.findNavController()?.navigate(HomeFragmentDirections.actionHomeFragmentToGameFragment(gameId))
            }
        )
        binding.gamesList?.adapter = adapter
        viewModel.games.observe(viewLifecycleOwner) {
//            adapter.gameData = it
//            adapter.notifyDataSetChanged()
            adapter.submitList(it)
            viewModel.initializeLiveData()
        }

        return binding.root
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        Timber.i("onActivityCreated")
    }

    override fun onStart() {
        super.onStart()
        Timber.i("onStart")
    }

    override fun onResume() {
        super.onResume()
        Timber.i("onResume")
    }

    override fun onPause() {
        super.onPause()
        Timber.i("onPause")
    }

    override fun onStop() {
        super.onStop()
        Timber.i("onStop")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Timber.i("onDestroyView")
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
