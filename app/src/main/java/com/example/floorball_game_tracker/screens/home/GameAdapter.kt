package com.example.floorball_game_tracker.screens.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.floorball_game_tracker.R
import com.example.floorball_game_tracker.database.games.DatabaseGame

class GameAdapter(var gameData: List<DatabaseGame>) :
    RecyclerView.Adapter<GameAdapter.ViewHolder>() {
    /**
     * ViewHolder houdt informatie bij over de views die getekend moeten worden
     */
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val gameHomeText: TextView = view.findViewById(R.id.game_item_home_text)
        val gameAwayText: TextView = view.findViewById(R.id.game_item_away_text)
        val gameHomeImage: ImageView = view.findViewById(R.id.game_item_home_image)
        val gameAwayImage: ImageView = view.findViewById(R.id.game_item_away_image)
    }

    // Aanmaken van de nieuwe views (wordt opgeroepen door Layout Manager)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.game_list_row_item, parent, false)

        return ViewHolder(view)
    }

    // Inhoud vervangen van de views (wordt opgeroepen door Layout Manager)
    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {
        // Het element uit de gameData halen op de gegeven positie en dan de inhoud vervangen van de view met dat element
        val gameItem = gameData.get(position)
        viewHolder.gameHomeText.text = gameItem.homeTeam
        viewHolder.gameAwayText.text = gameItem.awayTeam
        //  Ter voorbeeld
        viewHolder.gameHomeImage.setImageResource(R.drawable.ic_baseline_house_24)
        viewHolder.gameAwayImage.setImageResource(R.drawable.ic_baseline_open_in_new_24)
    }

    override fun getItemCount() = gameData.size
}
