package com.example.floorball_game_tracker.screens.addGame

import android.content.Context
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import androidx.annotation.RequiresApi
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.findNavController
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.databinding.FragmentAddGameBinding
import com.example.floorball_game_tracker.utils.setupSnackbar
import com.google.android.material.datepicker.CalendarConstraints
import com.google.android.material.datepicker.DateValidatorPointForward
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.snackbar.Snackbar
import timber.log.Timber

@RequiresApi(Build.VERSION_CODES.O)
class AddGameFragment : Fragment() {
    private lateinit var binding: FragmentAddGameBinding

    private val viewModel: AddGameViewModel by viewModels {
        // Get instance of the appContext to setup the database
        val appContext = requireActivity().application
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
        /**
         * Setting constraints to only make it possible to select dates into the future
         */
        val constraintsBuilder =
            CalendarConstraints.Builder()
                .setValidator(DateValidatorPointForward.now())
        val datePicker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("Select a date to play")
            .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
            .setCalendarConstraints(constraintsBuilder.build())
            .build()

        datePicker.addOnPositiveButtonClickListener {
            Timber.i("Date: ${datePicker.selection}")
            binding.dateGameText.text = datePicker.headerText
            viewModel.datePicked(it)
            viewModel.chooseDateDone()

        }
        viewModel.chooseDateEvent.observe(viewLifecycleOwner) {
            if (it) {
                datePicker.show(childFragmentManager, "addGameDatePicker")
            }
        }
        viewModel.saveEventClicked.observe(viewLifecycleOwner) { it ->
            if (it) {
                viewModel.saveGame(binding.inputHomeTeam.text.toString(), binding.inputAwayTeam.text.toString())
                // Verbergen van toetsenbord na input
                val imm =
                    requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(binding.saveNewGameBtn.windowToken, 0)
                // navigate to GameFragment

            }
        }
        viewModel.saveEventDone.observe(viewLifecycleOwner) {
            if(it){
                view?.findNavController()
                    ?.navigate(AddGameFragmentDirections.actionAddGameFragmentToHomeFragment())
            }
        }
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupSnackbar()
        //setupDatePicker()
    }

    private fun setupSnackbar() {
        view?.setupSnackbar(this, viewModel.snackbarText, Snackbar.LENGTH_SHORT)
    }
}
