package com.example.floorball_game_tracker.screens.utils

import android.view.View
import android.widget.ImageView
import androidx.databinding.BindingAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.screens.home.GameAdapter
import com.example.floorball_game_tracker.screens.home.GameApiStatus

@BindingAdapter("gameApiStatus")
fun ImageView.bindStatus(status: GameApiStatus) {
    when (status) {
        GameApiStatus.LOADING -> {
            visibility = View.VISIBLE
            setImageResource(R.drawable.loading_animation)
        }
        GameApiStatus.ERROR -> {
            visibility = View.VISIBLE
            setImageResource(R.drawable.ic_connection_error)
        }
        GameApiStatus.DONE -> {
            visibility = View.GONE
        }
    }
}
@BindingAdapter("listData")
fun bindRecyclerView(recyclerView: RecyclerView, data: List<Game>?) {
    val adapter = recyclerView.adapter as GameAdapter
    adapter.submitList(data)
}
