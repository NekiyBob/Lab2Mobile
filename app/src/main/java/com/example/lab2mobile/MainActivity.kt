package com.example.lab2mobile

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import data.ArtworkRepository
import com.example.lab2mobile.R
import com.example.lab2mobile.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val artworks = ArtworkRepository.artworks
    private var index: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ✅ восстановление индекса после поворота
        index = savedInstanceState?.getInt(KEY_INDEX) ?: 0

        binding.prevButton.setOnClickListener {
            if (index > 0) {
                index--
                render()
            }
        }

        binding.nextButton.setOnClickListener {
            if (index < artworks.lastIndex) {
                index++
                render()
            }
        }

        render()
    }

    private fun render() {
        val art = artworks[index]

        binding.artImage.setImageResource(art.imageResId)
        binding.titleText.setText(art.titleResId)

        val year = getString(R.string.year_format, art.year)
        val authorPlusYear = getString(R.string.author_year_format, getString(art.authorResId), year)
        binding.authorText.text = authorPlusYear

        // ✅ кнопки disabled на границах
        binding.prevButton.isEnabled = index > 0
        binding.nextButton.isEnabled = index < artworks.lastIndex
    }

    // ✅ сохранение состояния при повороте
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_INDEX, index)
        // Можно не сохранять isEnabled отдельно: оно вычисляется из index.
    }

    private companion object {
        private const val KEY_INDEX = "key_index"
    }
}