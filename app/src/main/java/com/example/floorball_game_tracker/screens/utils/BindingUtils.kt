package com.example.floorball_game_tracker.screens.utils

import android.view.View
import android.widget.ImageView
import androidx.core.net.toUri
import androidx.databinding.BindingAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.domain.Game
import com.example.floorball_game_tracker.screens.home.GameAdapter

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

/**
 * Uses Glide to load an image by URL
 */
@BindingAdapter("imageUrl")
fun bindImage(imgView: ImageView, imgUrl: String?) {
    imgUrl?.let {
        val imgUri = imgUrl.toUri().buildUpon().scheme("https").build()
        Glide.with(imgView.context)
            .load(imgUri)
            .apply(
                RequestOptions()
                    .placeholder(R.drawable.loading_animation)
                    .error(R.drawable.ic_baseline_sports_hockey_24)
            )
            .into(imgView)
    }
}
