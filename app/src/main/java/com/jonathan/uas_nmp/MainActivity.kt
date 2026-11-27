package com.jonathan.uas_nmp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.jonathan.uas_nmp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var allQuizzes: ArrayList<Quiz>
    private lateinit var adapter: QuizAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val playerName = intent.getStringExtra(LoginActivity.PLAYER_NAME)
        binding.txtPlayerName.text = "Selamat datang, " + playerName

        allQuizzes = arrayListOf(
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
        adapter = QuizAdapter(ArrayList(allQuizzes))


        binding.recHome.layoutManager = LinearLayoutManager(this)
        binding.recHome.setHasFixedSize(true)
        binding.recHome.adapter = adapter

        //isi spinner
        val difficulties = arrayOf("All", "Easy", "Medium", "Hard")
        val spinAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, difficulties)
        spinAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerDifficulty.adapter = spinAdapter

        binding.btnSearch.setOnClickListener {
            filterQuiz()
        }
    }
    private fun filterQuiz() {
        val selectedAnimes = arrayListOf<String>()
        if (binding.checkBoxNaruto.isChecked){
            selectedAnimes.add("Naruto")
        }
        if (binding.checkBoxOnePiece.isChecked){
            selectedAnimes.add("One Piece")
        }
        if (binding.checkBoxKimetsu.isChecked){
            selectedAnimes.add("Demon Slayer")
        }
        val isAllAnime = selectedAnimes.isEmpty()
        val selectedDifficulty = binding.spinnerDifficulty.selectedItem.toString()

        // Filter list
        val filteredList = allQuizzes.filter { quiz ->
            val matchAnime = isAllAnime || selectedAnimes.contains(quiz.namaAnime)
            val matchDifficulty = (selectedDifficulty == "All") || (quiz.difficulty == selectedDifficulty)
            matchAnime && matchDifficulty
        }

        if (filteredList.isEmpty()) {
            Toast.makeText(this, "Quiz tidak ditemukan", Toast.LENGTH_SHORT).show()
        }

        // Perbarui tampilan RecyclerView
        adapter.updateData(ArrayList(filteredList))
    }
}