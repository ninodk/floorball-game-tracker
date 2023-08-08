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
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.databinding.FragmentAboutClubBinding

class AboutClubFragment : Fragment() {
    private lateinit var binding: FragmentAboutClubBinding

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
            clubNameDoneBtn.setOnClickListener {
                clubName = clubNameInput.text.toString()
                invalidateAll()
                clubNameDoneBtn.visibility = View.GONE
                clubNameInput.visibility = View.GONE
                clubNameText.visibility = View.VISIBLE
                // Verbergen van toetsenbord na input
                val imm = requireContext().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(it.getWindowToken(), 0)
                // Adding a Toast
                Toast.makeText(requireContext(), "$clubName is your new club name!", Toast.LENGTH_SHORT).show()
            }
        }

        return binding.root
    }
}
