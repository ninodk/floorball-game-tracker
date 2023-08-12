package com.example.floorball_game_tracker.screens.club

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.core.content.ContextCompat.getSystemService
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.databinding.FragmentAboutClubBinding

class AboutClubFragment : Fragment() {
    private lateinit var binding: FragmentAboutClubBinding
    private val viewModel: AboutClubViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_about_club, container, false)

        binding.apply {
            viewModel = this@AboutClubFragment.viewModel
            lifecycleOwner = this@AboutClubFragment


        }
        viewModel.saveEvent.observe(viewLifecycleOwner) { saveEvent ->
            if (saveEvent) {
                viewModel.saveClub(binding.clubNameInput.text.toString())
                viewModel.saveEventDone()
                binding.clubNameDoneBtn.visibility = View.GONE
                binding.clubNameInput.visibility = View.GONE
                binding.clubNameText.visibility = View.VISIBLE
                // Verbergen van toetsenbord na input
                val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(binding.clubNameDoneBtn.getWindowToken(), 0)
                // Adding a Toast
                Toast.makeText(requireContext(), "${viewModel.clubName} is your new club name!", Toast.LENGTH_SHORT).show()
            }
        }

        return binding.root
    }
}
