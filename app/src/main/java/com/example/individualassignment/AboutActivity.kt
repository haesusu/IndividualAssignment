package com.example.individualassignment

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.individualassignment.databinding.ActivityAboutBinding

class AboutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNav()

        binding.btnGithub.setOnClickListener {
            val githubUrl = "https://github.com/haesusu/IndividualAssignment"
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(githubUrl))
            startActivity(browserIntent)
        }
    }

    private fun setupBottomNav() {
        binding.bottomNavAbout.selectedItemId = R.id.nav_about
        binding.bottomNavAbout.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_main -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                    true
                }
                R.id.nav_saved -> {
                    startActivity(Intent(this, SavedActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                    true
                }
                R.id.nav_about -> true
                else -> false
            }
        }
    }
}