package com.example.floorball_game_tracker.screens.game

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.databinding.FragmentGameBinding
import timber.log.Timber

class GameFragment : Fragment() {
    private lateinit var binding: FragmentGameBinding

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
        binding = DataBindingUtil.inflate(inflater, R.layout.fragment_game, container, false)

        binding.gameBook = GameBook()

        binding.apply {
            gameBook?.newGame()
            homeTeamTxt.text = gameBook?.homeTeam
            awayTeamTxt.text = gameBook?.awayTeam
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
