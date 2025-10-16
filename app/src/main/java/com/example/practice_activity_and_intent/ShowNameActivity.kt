package com.example.practice_activity_and_intent

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.practice_activity_and_intent.databinding.ActivityShowNameBinding

class ShowNameActivity : AppCompatActivity() {

    private lateinit var binding: ActivityShowNameBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShowNameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val textName = intent.getStringExtra("KEY_NAME")
        binding.name.text = textName

        binding.buttonBack.setOnClickListener {
            this.finish()
        }
    }
}