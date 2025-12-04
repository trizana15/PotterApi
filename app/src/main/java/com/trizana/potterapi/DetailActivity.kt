// DetailActivity.kt
package com.trizana.potterapi

import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.trizana.potterapi.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    // Konstanta untuk kunci pengiriman data Intent
    companion object {
        const val EXTRA_BOOK = "extra_book"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Menggunakan View Binding
        val binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Menyembunyikan ActionBar bawaan (opsional, tapi disarankan)
        supportActionBar?.hide()

        val title = intent.getStringExtra("TITLE")
        val subTitle = intent.getStringExtra("SUBTITLE")
        val release = intent.getStringExtra("RELEASE")
        val cover = intent.getStringExtra("COVER")
        val desc = intent.getStringExtra("DESCRIPTION")
        val pages = intent.getIntExtra("PAGES",0)

        binding.txtTitleDetail.text = title
        binding.txtSubTitle.text = title
        binding.txtReleaseDetail.text = release
        binding.txtDescriptionDetail.text = desc
        binding.txtPagesDetail.text = "Pages: $pages"
        Glide.with(this).load(cover).into(binding.imgCoverDetail)

        Glide.with(this)
            .load(cover)
            .into(binding.imgCoverDetail)

    }
}