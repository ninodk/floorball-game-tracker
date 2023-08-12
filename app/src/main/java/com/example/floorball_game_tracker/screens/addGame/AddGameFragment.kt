package com.example.floorball_game_tracker.screens.addGame

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.findNavController
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.database.FloorballDatabase
import com.example.floorball_game_tracker.databinding.FragmentAddGameBinding

class AddGameFragment : Fragment() {
    private lateinit var binding: FragmentAddGameBinding

    private val viewModel: AddGameViewModel by viewModels {
        getAddGameViewModelFactory()
    }

    private fun getAddGameViewModelFactory(): AddGameViewModelFactory {
        // Get instance of the appContext to setup the database
        val appContext = requireNotNull(this.activity).application
        val database = FloorballDatabase.getInstance(appContext).databaseGameDao

        // Use a factory to pass the database reference and the application context to the viewModel
        return AddGameViewModelFactory(database, appContext)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_add_game, container, false)

        binding.apply {
            viewModel = this@AddGameFragment.viewModel
            lifecycleOwner = this@AddGameFragment.viewLifecycleOwner
        }

        viewModel.saveEvent.observe(viewLifecycleOwner) { saveEvent ->
            if (saveEvent) {
                viewModel.saveGame(binding.inputHomeTeam.text.toString(), binding.inputAwayTeam.text.toString())
                // navigate to GameFragment
                view?.findNavController()?.navigate(AddGameFragmentDirections.actionAddGameFragmentToGameFragment())
                viewModel.saveEventDone()
            }
        }

        return binding.root
    }
}
