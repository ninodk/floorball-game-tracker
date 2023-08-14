package com.example.floorball_game_tracker.screens.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.database.games.DatabaseGame

/**
 * ListAdapter krijgt de game data binnen door de submitlist die wordt aangeroepen in HomeFragment
 */
class GameAdapter : ListAdapter<DatabaseGame, ViewHolder>(GameDiffCallback()) {
    // Aanmaken van de nieuwe views (wordt opgeroepen door Layout Manager)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder.from(parent)
    }

    // Inhoud vervangen van de views (wordt opgeroepen door Layout Manager)
    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {
        // Het element uit de gameData halen op de gegeven positie en dan de inhoud vervangen van de view met dat element
        // val gameItem = gameData.get(position)
        val gameItem = getItem(position)
        viewHolder.bind(gameItem)
    }

    // override fun getItemCount() = gameData.size
}

/**
 * ViewHolder houdt informatie bij over de views die getekend moeten worden
 */
class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    private val gameHomeText: TextView = itemView.findViewById(R.id.game_item_home_text)
    private val gameAwayText: TextView = itemView.findViewById(R.id.game_item_away_text)
    private val gameHomeImage: ImageView = itemView.findViewById(R.id.game_item_home_image)
    private val gameAwayImage: ImageView = itemView.findViewById(R.id.game_item_away_image)

    fun bind(gameItem: DatabaseGame) {
        gameHomeText.text = gameItem.homeTeam
        gameAwayText.text = gameItem.awayTeam
        //  Ter voorbeeld
        gameHomeImage.setImageResource(R.drawable.ic_baseline_house_24)
        gameAwayImage.setImageResource(R.drawable.ic_baseline_open_in_new_24)
    }

    companion object {
        fun from(parent: ViewGroup): ViewHolder {
            val view =
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.game_list_row_item, parent, false)
            return ViewHolder(view)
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
