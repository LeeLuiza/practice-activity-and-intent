package com.example.practice_activity_and_intent

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.practice_activity_and_intent.databinding.ActivityShowFullNameBinding

class ShowFullNameActivity : AppCompatActivity() {

    private lateinit var binding: ActivityShowFullNameBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityShowFullNameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val user: User = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("KEY_USER", User::class.java) as User
        } else {
            intent.getSerializableExtra("KEY_USER") as User
        }

        binding.name.text = user.name
        binding.surname.text = user.surname
        binding.age.text = user.age.toString()

        binding.buttonBack.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}