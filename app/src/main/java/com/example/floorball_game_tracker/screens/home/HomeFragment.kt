package com.example.floorball_game_tracker.screens.home

import android.app.Activity
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.findNavController
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.databinding.FragmentHomeBinding
import com.google.android.material.chip.Chip
import timber.log.Timber

@RequiresApi(Build.VERSION_CODES.O)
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
        addChips(
            listOf("Tomorrow", "Today")
        )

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

    /**
     * Voor een lijst van chips gaan we voor elk een chip gaan inflaten (op basis van filter_chip layout)
     *      we zetten properties text en tag erop
     *      tag geven en of de chip gechecked is geven we mee aan de filter chip functie
     */
    private fun addChips(chips: List<String>) {
        val chipGroup = binding.chipGroup
        val inflater = LayoutInflater.from(chipGroup?.context)
        chips.forEach {
            val chip = inflater.inflate(R.layout.filter_chip, chipGroup, false) as Chip
            chip.text = it // Today, tomorrow, ...
            chip.tag = it // elke view heeft een tag waar we laten naar kunnen verwijzen (niet zichtbaar, maar handig als tekst vertaald wordt enz)
            chip.setOnCheckedChangeListener {
                button, isChecked ->
                //
                viewModel.filterChip(button.tag as String, isChecked) // button.tag == it
            }
            // Definiëren van de locatie van de chip binnen de chipgroup
            chipGroup?.addView(chip)
        }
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
