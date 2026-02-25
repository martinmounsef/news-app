package com.example.lab1

import android.graphics.drawable.Drawable
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rvNews = findViewById<RecyclerView>(R.id.rvNews)

        val newsList = listOf(
            NewsItem(
                title = "News 1",
                description = "This is Description 1",
                imageResId = android.R.drawable.ic_menu_manage
            ),
            NewsItem(
                title = "News 2",
                description = "This is Description 2",
                imageResId = android.R.drawable.ic_menu_agenda
            ),
            NewsItem(
                title = "News 3",
                description = "This is Description 3",
                imageResId = android.R.drawable.ic_menu_directions
            ),
            NewsItem(
                title = "News 4",
                description = "This is Description 4",
                imageResId = android.R.drawable.ic_menu_compass
            ),
            NewsItem(
                title = "News 5",
                description = "This is Description 5",
                imageResId = android.R.drawable.ic_menu_edit
            ),
            NewsItem(
                title = "News 6",
                description = "This is Description 6",
                imageResId = android.R.drawable.ic_dialog_info
            )
        )

        rvNews.layoutManager = LinearLayoutManager(this)
        rvNews.adapter = NewsAdapter(newsList)

        // Bonus: divider between items
        val divider = DividerItemDecoration(this, DividerItemDecoration.VERTICAL)
        val dividerDrawable: Drawable? = AppCompatResources.getDrawable(this, R.drawable.divider_news)
        if (dividerDrawable != null) {
            divider.setDrawable(dividerDrawable)
        }
        rvNews.addItemDecoration(divider)
    }
}