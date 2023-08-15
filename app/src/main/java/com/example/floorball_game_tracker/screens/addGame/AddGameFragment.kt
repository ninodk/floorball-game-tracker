package com.example.floorball_game_tracker.screens.addGame

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.findNavController
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.databinding.FragmentAddGameBinding

class AddGameFragment : Fragment() {
    private lateinit var binding: FragmentAddGameBinding

    private val viewModel: AddGameViewModel by viewModels {
        // Get instance of the appContext to setup the database
        val appContext = requireNotNull(this.activity).application
        // val database = FloorballDatabase.getInstance(appContext).databaseGameDao

        // Use a factory to pass the database reference and the application context to the viewModel
        AddGameViewModelFactory(appContext)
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
                // Verbergen van toetsenbord na input
                val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(binding.saveNewGameBtn.windowToken, 0)
                // navigate to GameFragment
                view?.findNavController()?.navigate(AddGameFragmentDirections.actionAddGameFragmentToHomeFragment())
                viewModel.saveEventDone()
            }
        }
        return binding.root
    }
}
