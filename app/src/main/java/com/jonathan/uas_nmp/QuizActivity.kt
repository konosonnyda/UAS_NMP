package com.jonathan.uas_nmp

import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.jonathan.uas_nmp.databinding.ActivityQuizBinding
import org.json.JSONObject

class QuizActivity : AppCompatActivity() {
    private lateinit var binding: ActivityQuizBinding

    companion object {
        val QUIZ_ID = "quiz_id"
        val API_URL = "https://manliness-carmaker-portside.ngrok-free.dev/priasolo/"
    }
    private var questionList = ArrayList<Question>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        questionList = arrayListOf(
//            Question(
//                1,
//                "Siapa nama ninja dari desa Konoha yang menjadi Hokage ke-7?",
//                null,
//                arrayListOf(
//                    Answer(1, "Naruto Uzumaki", 1),
//                    Answer(2, "Sasuke Uchiha", 0),
//                    Answer(3, "Sakura Haruno", 0),
//                    Answer(4, "Kakashi Hatake", 0)
//                )
//            ),
//            Question(
//                2,
//                "Siapa nama guru dari Tim 7?",
//                null,
//                arrayListOf(
//                    Answer(5, "Iruka", 0),
//                    Answer(6, "Kakashi", 1),
//                    Answer(7, "Jiraiya", 0),
//                    Answer(8, "Might Guy", 0)
//                )
//            ),
//            Question(
//                3,
//                "Siapa nama kapten kelompok Topi Jerami?",
//                null,
//                arrayListOf(
//                    Answer(9, "Roronoa Zoro", 0),
//                    Answer(10, "Sanji", 0),
//                    Answer(11, "Monkey D. Luffy", 1),
//                    Answer(12, "Usopp", 0)
//                )
//            )
//        )

        tampilkanSoal()
    }

    override fun onResume() {
        super.onResume()

        val q = Volley.newRequestQueue(this)
        val url = API_URL + "get_questions.php"

        val quizId = intent.getIntExtra(QUIZ_ID, -1)

        val stringRequest = object : StringRequest(Request.Method.POST, url,
            {
                Log.d("cekparams", it)
                val obj = JSONObject(it)
                if(obj.getString("result") == "SUCCESS") {
                    val data = obj.getJSONArray("data")
                    val sType = object : TypeToken<List<Question>>() {}.type
                    questionList = Gson().fromJson(data.toString(), sType) as ArrayList<Question>
                    Log.d("apiresult", questionList.toString())
                    tampilkanSoal()
                }
            },
            {
                Log.d("cekparams", it.message.toString())
            }
        ) {
            override fun getParams(): MutableMap<String, String> {
                val params = HashMap<String, String>()
                params["quiz_id"] = quizId.toString()

                return params
            }
        }
        q.add(stringRequest)
    }

    private fun tampilkanSoal() {
        binding.viewPagerQuestion.adapter = QuestionAdapter(
            this,
            questionList
        )

        binding.txtQuizTitle.text = intent.getStringExtra("quiz_title") ?: "Quiz"
    }
}