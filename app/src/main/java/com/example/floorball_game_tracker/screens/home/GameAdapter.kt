package com.example.floorball_game_tracker.screens.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.database.games.DatabaseGame
import com.example.floorball_game_tracker.databinding.GameListRowItemBinding

/**
 * ListAdapter krijgt de game data binnen door de submitlist die wordt aangeroepen in HomeFragment
 */
class GameAdapter(val clickListener: GamesListener) : ListAdapter<DatabaseGame, ViewHolder>(GameDiffCallback()) {
    // Aanmaken van de nieuwe views (wordt opgeroepen door Layout Manager)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder.from(parent)

    // Inhoud vervangen van de views (wordt opgeroepen door Layout Manager)
    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {
        // Het element uit de gameData halen op de gegeven positie en dan de inhoud vervangen van de view met dat element
        // val gameItem = gameData.get(position)
        val gameItem = getItem(position)
        viewHolder.bind(clickListener, gameItem)
    }

    // override fun getItemCount() = gameData.size
}

/**
 * ViewHolder houdt informatie bij over de views die getekend moeten worden
 */
class ViewHolder(val binding: GameListRowItemBinding) : RecyclerView.ViewHolder(binding.root) {

    fun bind(clickListener: GamesListener, gameItem: DatabaseGame) {
        binding.gameItemHomeText.text = gameItem.homeTeam
        binding.gameItemAwayText.text = gameItem.awayTeam
        //  Ter voorbeeld
        binding.gameItemHomeImage.setImageResource(R.drawable.ic_baseline_house_24)
        binding.gameItemAwayImage.setImageResource(R.drawable.ic_baseline_open_in_new_24)

        binding.game = gameItem
        binding.clickListener = clickListener
        binding.executePendingBindings()
    }

    companion object {
        fun from(parent: ViewGroup): ViewHolder {
            val layoutInflater = LayoutInflater.from(parent.context)
            val binding = GameListRowItemBinding.inflate(layoutInflater, parent, false)
            return ViewHolder(binding)
        }
    }
}

class GameDiffCallback : DiffUtil.ItemCallback<DatabaseGame>() {
    override fun areItemsTheSame(oldGame: DatabaseGame, newGame: DatabaseGame): Boolean {
        return oldGame.gameId == newGame.gameId
    }

    override fun areContentsTheSame(oldGame: DatabaseGame, newGame: DatabaseGame): Boolean {
        return oldGame == newGame // werkt perfect aangezien het een data klasse is
    }
}
class GamesListener(val clickListener: (gameId: Long) -> Unit) {
    fun onClick(databaseGame: DatabaseGame) = clickListener(databaseGame.gameId)
}
