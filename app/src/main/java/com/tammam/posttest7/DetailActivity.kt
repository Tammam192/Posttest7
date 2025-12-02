package com.tammam.posttest7

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.tammam.posttest7.databinding.ActivityDetailBinding
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title")
        val originalTitle = intent.getStringExtra("originalTitle")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val pages = intent.getIntExtra("pages", 0)
        val cover = intent.getStringExtra("cover")

        binding.txtDetailTitle.text = title
        binding.txtOriginalTitle.text = originalTitle ?: ""
        binding.txtDetailRelease.text = releaseDate
        binding.txtDetailDesc.text = description
        binding.txtPages.text = "Pages: $pages"

        Glide.with(this)
            .load(cover)
            .fitCenter()
            .into(binding.imgDetailCover)
    }
}

