package com.example.ppb_woof.data

import androidx.compose.ui.graphics.Color
import com.example.ppb_woof.R

object DataSource {
    val dogs = listOf(
        Dog(1, R.string.dog_name_1, 2, R.string.dog_description_1, Color(0xFFE57373)), // Merah
        Dog(2, R.string.dog_name_2, 16, R.string.dog_description_2, Color(0xFFF06292)), // Pink
        Dog(3, R.string.dog_name_3, 2, R.string.dog_description_3, Color(0xFFBA68C8)), // Ungu
        Dog(4, R.string.dog_name_4, 2, R.string.dog_description_4, Color(0xFF7986CB)), // Biru
        Dog(5, R.string.dog_name_5, 8, R.string.dog_description_5, Color(0xFF4FC3F7)), // Biru Muda
        Dog(6, R.string.dog_name_6, 8, R.string.dog_description_6, Color(0xFF4DB6AC)), // Teal
        Dog(7, R.string.dog_name_7, 14, R.string.dog_description_7, Color(0xFF81C784)), // Hijau
        Dog(8, R.string.dog_name_8, 2, R.string.dog_description_8, Color(0xFFFFD54F)), // Kuning
        Dog(9, R.string.dog_name_9, 2, R.string.dog_description_9, Color(0xFFA1887F))  // Coklat
    )
}
