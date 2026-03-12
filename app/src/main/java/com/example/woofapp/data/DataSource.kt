package com.example.woofapp.data

import com.example.woofapp.R
import com.example.woofapp.model.Dog

object DataSource {
    val dogs = listOf(
        Dog(
            imageResourceId = R.drawable.dog1,
            name = R.string.dog_name_1,
            age = 2,
            hobbies = R.string.dog_description_1
        ),
        Dog(
            imageResourceId = R.drawable.dog2,
            name = R.string.dog_name_2,
            age = 16,
            hobbies = R.string.dog_description_2
        ),
        Dog(
            imageResourceId = R.drawable.dog3,
            name = R.string.dog_name_3,
            age = 2,
            hobbies = R.string.dog_description_3
        ),
        Dog(
            imageResourceId = R.drawable.dog4,
            name = R.string.dog_name_4,
            age = 8,
            hobbies = R.string.dog_description_4
        ),
        Dog(
            imageResourceId = R.drawable.dog5,
            name = R.string.dog_name_5,
            age = 8,
            hobbies = R.string.dog_description_5
        ),
        Dog(
            imageResourceId = R.drawable.dog6,
            name = R.string.dog_name_6,
            age = 14,
            hobbies = R.string.dog_description_6
        )
    )
}
