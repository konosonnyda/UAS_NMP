package com.jonathan.uas_nmp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.jonathan.uas_nmp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val playerName = intent.getStringExtra(LoginActivity.PLAYER_NAME)
        binding.txtPlayerName.text = playerName

        var quizzes: ArrayList<Quiz> = arrayListOf(
            Quiz(
                1,
                "Naruto",
                "Easy",
                "Siapa nama ninja dari desa Konoha yang menjadi Hokage ke-7?",
                R.drawable.naruto,
                "Naruto Uzumaki",
                arrayListOf(
                    "Sasuke Uchiha",
                    "Naruto Uzumaki",
                    "Kakashi Hatake",
                    "Itachi Uchiha"
                )
            ),

            Quiz(
                2,
                "Naruto",
                "Medium",
                "Siapa nama guru dari Tim 7?",
                R.drawable.naruto,
                "Kakashi Hatake",
                arrayListOf(
                    "Jiraiya",
                    "Orochimaru",
                    "Kakashi Hatake",
                    "Might Guy"
                )
            ),

            Quiz(
                3,
                "One Piece",
                "Easy",
                "Siapa kapten kelompok Topi Jerami?",
                R.drawable.luffy,
                "Monkey D. Luffy",
                arrayListOf(
                    "Roronoa Zoro",
                    "Sanji",
                    "Monkey D. Luffy",
                    "Usopp"
                )
            ),

            Quiz(
                4,
                "One Piece",
                "Hard",
                "Apa nama kapal pertama kelompok Topi Jerami?",
                R.drawable.luffy,
                "Going Merry",
                arrayListOf(
                    "Thousand Sunny",
                    "Going Merry",
                    "Red Force",
                    "Oro Jackson"
                )
            ),

            Quiz(
                5,
                "Demon Slayer",
                "Medium",
                "Siapa nama adik dari Tanjiro Kamado?",
                R.drawable.tanjiro,
                "Nezuko Kamado",
                arrayListOf(
                    "Kanao Tsuyuri",
                    "Shinobu Kocho",
                    "Nezuko Kamado",
                    "Mitsuri Kanroji"
                )
            )
        )
        binding.recHome.layoutManager = LinearLayoutManager(this)
        binding.recHome.setHasFixedSize(true)
        binding.recHome.adapter = QuizAdapter(quizzes)
    }
}