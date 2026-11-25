package com.jonathan.uas_nmp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.jonathan.uas_nmp.databinding.ActivityLoginActivityBinding

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginActivityBinding

    companion object{
        val PLAYER_NAME = "player_name"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnStart.setOnClickListener {
            val playerName = binding.txtInputNama.text.toString()
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra(PLAYER_NAME,playerName)
            startActivity(intent)
        }
    }
}