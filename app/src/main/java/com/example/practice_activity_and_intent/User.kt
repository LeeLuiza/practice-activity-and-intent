package com.example.practice_activity_and_intent

import java.io.Serializable

data class User (
    val name: String,
    val surname: String,
    val age: Int
) : Serializable