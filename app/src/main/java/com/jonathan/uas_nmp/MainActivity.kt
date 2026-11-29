    package com.jonathan.uas_nmp

    import android.os.Bundle
    import android.util.Log
    import android.widget.ArrayAdapter
    import android.widget.Toast
    import androidx.activity.enableEdgeToEdge
    import androidx.appcompat.app.AppCompatActivity
    import androidx.core.view.ViewCompat
    import androidx.core.view.WindowInsetsCompat
    import androidx.recyclerview.widget.LinearLayoutManager
    import com.android.volley.Request
    import com.android.volley.Response
    import com.android.volley.toolbox.StringRequest
    import com.android.volley.toolbox.Volley
    import com.google.gson.Gson
    import com.google.gson.reflect.TypeToken
    import com.jonathan.uas_nmp.QuizActivity.Companion.API_URL
    import com.jonathan.uas_nmp.databinding.ActivityMainBinding
    import org.json.JSONObject

    class MainActivity : AppCompatActivity() {
        private lateinit var binding: ActivityMainBinding
        var allQuizzes: ArrayList<Quiz> = ArrayList()
        private lateinit var adapter: QuizAdapter

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            binding = ActivityMainBinding.inflate(layoutInflater)
            setContentView(binding.root)


            val playerName = intent.getStringExtra(LoginActivity.PLAYER_NAME)
            binding.txtPlayerName.text = "Selamat datang, " + playerName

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

        override fun onResume() {
            super.onResume()
            val q = Volley.newRequestQueue(this)
            val url = API_URL + "get_quiz.php"
            var stringRequest = StringRequest(
                Request.Method.POST, url,
                {
                    Log.d("apiresult", it)
                    val obj = JSONObject(it)
                    if(obj.getString("result") == "SUCCESS") {
                        val data = obj.getJSONArray("data")
                        val sType = object : TypeToken<List<Quiz>>() {}.type
                        allQuizzes = Gson().fromJson(data.toString(), sType) as ArrayList<Quiz>
                        Log.d("apiresult", allQuizzes.toString())

                        filterQuiz()
                    }
                },
                {
                    Log.e("apiresult", it.message.toString())
                })
            q.add(stringRequest)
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
                val matchAnime = isAllAnime || selectedAnimes.contains(quiz.category)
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