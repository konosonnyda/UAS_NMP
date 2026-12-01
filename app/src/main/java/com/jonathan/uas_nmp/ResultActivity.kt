package com.jonathan.uas_nmp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.jonathan.uas_nmp.QuizActivity.Companion.QUIZ_ID
import com.jonathan.uas_nmp.QuizActivity.Companion.SKOR_AKHIR
import com.jonathan.uas_nmp.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val score = intent.getIntExtra(SKOR_AKHIR, 0)
        val quizId = intent.getIntExtra(QUIZ_ID, 0)
        Log.d("Quiz ID", quizId.toString())
        val quizTitle = intent.getStringExtra("QUIZ_TITLE") ?: "Anime Quiz"

        binding.txtYourScore.text = score.toString() + "/100"
        binding.btnReplay.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra(QUIZ_ID, quizId)
//            intent.putExtra("QUIZ_TITLE", quizTitle)
            startActivity(intent)
            finish()
        }
        binding.btnHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
        binding.btnShare.setOnClickListener {
            val pesanShare = "Aku baru saja menyelesaikan $quizTitle dan mendapat skor $score/100!"
            val sendIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, pesanShare)
                type = "text/plain"
            }
            val shareIntent = Intent.createChooser(sendIntent, "Bagikan skor kamu lewat:")
            startActivity(shareIntent)
        }
    }
}