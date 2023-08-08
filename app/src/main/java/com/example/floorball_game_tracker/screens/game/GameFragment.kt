package com.example.floorball_game_tracker.screens.game

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.databinding.FragmentGameBinding

class GameFragment : Fragment() {
    private lateinit var binding: FragmentGameBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_game, container, false)

        binding.gameBook = GameBook()

        binding.apply {
            newGame()
            invalidateAll()
            binding.goalHomeBtn.setOnClickListener {
                gameBook?.updateHomeScore()
                invalidateAll()
            }
            binding.goalAwayBtn.setOnClickListener {
                gameBook?.updateAwayScore()
                invalidateAll()
            }
        }
        return binding.root
    }

    private fun newGame() {
        binding.apply {
            gameBook?.newGame()
            homeTeamTxt.text = gameBook?.homeTeam
            awayTeamTxt.text = gameBook?.awayTeam
            invalidateAll()
        }
    }
}
