package com.jonathan.uas_nmp

import android.content.Intent
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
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
        val SKOR_AKHIR = "skor_akhir"
    }
    private var questionList = ArrayList<Question>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)

        QuestionFragment.userAnswers.clear()

        binding.btnSubmit.visibility = View.INVISIBLE

        binding.btnSubmit.setOnClickListener {
            selesaikanKuis()
        }

        binding.viewPagerQuestion.registerOnPageChangeCallback(
            object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    super.onPageSelected(position)
                    UpdateSubmitButtonVisibility(position)
                }
            }
        )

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
    private fun selesaikanKuis() {
        val jumlahBenar = QuestionFragment.userAnswers.values.count { it == 1 }
        val scoreMultiplier = 100 / questionList.count()
        val skorAkhir = jumlahBenar * scoreMultiplier

        QuestionFragment.userAnswers.clear()

        val quizId = intent.getIntExtra(QUIZ_ID, 0)
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra(SKOR_AKHIR, skorAkhir)
        intent.putExtra(QUIZ_ID, quizId)
        startActivity(intent)
        finish()
    }

    private fun UpdateSubmitButtonVisibility(position: Int) {
        if(questionList.count() > 0) {
            if (position == questionList.count() - 1) {
                binding.btnSubmit.visibility = View.VISIBLE
            } else {
                binding.btnSubmit.visibility = View.INVISIBLE
            }
        }
    }
}