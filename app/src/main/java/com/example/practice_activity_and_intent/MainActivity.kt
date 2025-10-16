package com.example.practice_activity_and_intent

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.practice_activity_and_intent.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonShowName.setOnClickListener {
            val name = binding.enterName.text

            if (name.isEmpty()) {
                val toast = Toast.makeText(this, "Enter a name", Toast.LENGTH_LONG)
                toast.show()
            } else {
                val intent = Intent(this, ShowNameActivity::class.java)
                intent.putExtra("KEY_NAME", name.toString())
                startActivity(intent)
            }
        }

        binding.buttonShowFullName.setOnClickListener {
            val intent = Intent(this, ShowFullNameActivity::class.java)

            val name = binding.enterName.text.toString()
            val surname = binding.enterSurname.text.toString()
            val age = binding.enterAge.text.toString()

            if (name.isEmpty() && surname.isEmpty() && age.isEmpty()) {
                val toast = Toast.makeText(this, "Fill in all fields", Toast.LENGTH_LONG)
                toast.show()
            } else {
                val user = User(name, surname, age.toInt())

                intent.putExtra("KEY_USER", user)
                startActivity(intent)
            }
        }
    }
}