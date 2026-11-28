package com.example.individualassignment

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.individualassignment.databinding.ActivitySavedBinding

class SavedActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySavedBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySavedBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNav()
        loadSavedList()
        setupButtons()
    }

    private fun setupBottomNav() {
        binding.bottomNavSaved.selectedItemId = R.id.nav_saved
        binding.bottomNavSaved.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_main -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                    true
                }
                R.id.nav_saved -> true
                R.id.nav_about -> {
                    startActivity(Intent(this, AboutActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                    true
                }
                else -> false
            }
        }
    }

    private fun loadSavedList() {
        val prefs = getSharedPreferences("TaskMatePrefs", Context.MODE_PRIVATE)
        val historyList = prefs.getString("historyList", "") ?: ""

        // Sembunyikan baris tambahan sebab semua rekod dipaparkan dalam senarai
        binding.tvSavedDeadlineDiff.visibility = View.GONE
        binding.tvSavedHours.visibility = View.GONE
        binding.tvSavedPriority.visibility = View.GONE
        binding.tvSavedTarget.visibility = View.GONE
        binding.tvSavedAdvice.visibility = View.GONE

        if (historyList.isEmpty()) {
            binding.tvSavedTask.text = "No saved records yet."
        } else {
            binding.tvSavedTask.text = historyList
        }
    }

    private fun setupButtons() {
        binding.btnReload.setOnClickListener {
            val prefs = getSharedPreferences("TaskMatePrefs", Context.MODE_PRIVATE)
            if (!prefs.getBoolean("hasRecord", false)) {
                Toast.makeText(this, "No saved record to reload.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, MainActivity::class.java).apply {
                putExtra("IS_RELOAD", true)
            }
            startActivity(intent)
            overridePendingTransition(0, 0)
            finish()
        }

        binding.btnClearHistory.setOnClickListener {
            val prefs = getSharedPreferences("TaskMatePrefs", Context.MODE_PRIVATE)
            prefs.edit().clear().apply()
            loadSavedList()
            Toast.makeText(this, "All saved history cleared.", Toast.LENGTH_SHORT).show()
        }
    }
}