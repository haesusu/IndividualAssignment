package com.example.individualassignment

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.individualassignment.databinding.ActivityMainBinding
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var latestShareSummary: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNav()
        setupButtons()
        checkReloadedData()
    }

    private fun setupBottomNav() {
        binding.bottomNavMain.selectedItemId = R.id.nav_main
        binding.bottomNavMain.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_main -> true
                R.id.nav_saved -> {
                    startActivity(Intent(this, SavedActivity::class.java))
                    overridePendingTransition(0, 0)
                    finish()
                    true
                }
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

    private fun checkReloadedData() {
        if (intent.getBooleanExtra("IS_RELOAD", false)) {
            val prefs = getSharedPreferences("TaskMatePrefs", Context.MODE_PRIVATE)
            binding.etTaskName.setText(prefs.getString("taskName", ""))
            binding.etDays.setText(prefs.getInt("days", 1).toString())
            binding.etHours.setText(prefs.getString("hours", ""))

            when (prefs.getString("difficulty", "Easy")) {
                "Medium" -> binding.rbMedium.isChecked = true
                "Hard" -> binding.rbHard.isChecked = true
                else -> binding.rbEasy.isChecked = true
            }
            Toast.makeText(this, "Reloaded into calculator!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupButtons() {
        binding.btnAnalyze.setOnClickListener {
            val taskName = binding.etTaskName.text.toString().trim()
            val daysText = binding.etDays.text.toString().trim()
            val hoursText = binding.etHours.text.toString().trim()

            if (taskName.isEmpty()) {
                binding.etTaskName.error = "Please enter a task name"
                binding.etTaskName.requestFocus()
                return@setOnClickListener
            }

            val days = daysText.toIntOrNull()
            if (days == null || days <= 0 || days > 365) {
                binding.etDays.error = "Enter valid days (1 - 365)"
                binding.etDays.requestFocus()
                return@setOnClickListener
            }

            val hours = hoursText.toDoubleOrNull()
            if (hours == null || hours <= 0.0 || hours > 500.0) {
                binding.etHours.error = "Enter valid hours (0.5 - 500)"
                binding.etHours.requestFocus()
                return@setOnClickListener
            }

            val difficulty = when (binding.rgDifficulty.checkedRadioButtonId) {
                R.id.rbMedium -> "Medium"
                R.id.rbHard -> "Hard"
                else -> "Easy"
            }

            val dailyTarget = hours / days
            val formattedTarget = String.format(Locale.US, "%.1f hrs/day", dailyTarget)

            val priority: String
            val advice: String

            if (days <= 2 || dailyTarget >= 3.0) {
                priority = "CRITICAL - DO NOW"
                advice = if (difficulty == "Hard") {
                    "Start tonight in 2 focused sessions."
                } else {
                    "Complete immediately before deadline."
                }
            } else if (days <= 5 || difficulty == "Hard" || dailyTarget >= 1.5) {
                priority = "HIGH - SCHEDULE SOON"
                advice = "Block daily study slots starting today."
            } else {
                priority = "NORMAL - ON TRACK"
                advice = "Maintain steady progress each day."
            }

            binding.tvResultPriority.text = "Priority: $priority"
            binding.tvResultTarget.text = "Daily Target: $formattedTarget"
            binding.tvResultAdvice.text = "Advice: $advice"

            val prefs = getSharedPreferences("TaskMatePrefs", Context.MODE_PRIVATE)
            val oldHistory = prefs.getString("historyList", "") ?: ""

            val newEntry = "Task: $taskName\n" +
                    "Deadline: $days Days | $difficulty | Est. Hours: $hours hrs\n" +
                    "Priority: $priority\n" +
                    "Target: $formattedTarget | Advice: $advice"

            val updatedHistory = if (oldHistory.isEmpty()) {
                newEntry
            } else {
                "$newEntry\n----------------------------------------\n$oldHistory"
            }

            prefs.edit().apply {
                putBoolean("hasRecord", true)
                putString("historyList", updatedHistory)
                putString("taskName", taskName)
                putInt("days", days)
                putString("difficulty", difficulty)
                putString("hours", hours.toString())
                putString("priority", priority)
                putString("target", formattedTarget)
                putString("advice", advice)
                apply()
            }

            latestShareSummary = "TaskMate Plan for '$taskName'\n" +
                    "Priority: $priority\n" +
                    "Daily Target: $formattedTarget\n" +
                    "Advice: $advice"

            Toast.makeText(this, "Analysis complete & saved!", Toast.LENGTH_SHORT).show()
        }

        binding.btnReset.setOnClickListener {
            binding.etTaskName.text.clear()
            binding.etDays.text.clear()
            binding.etHours.text.clear()
            binding.rbEasy.isChecked = true
            binding.etTaskName.error = null
            binding.etDays.error = null
            binding.etHours.error = null

            binding.tvResultPriority.text = "Priority: -"
            binding.tvResultTarget.text = "Daily Target: -"
            binding.tvResultAdvice.text = "Advice: Enter task details above and tap Analyze."
            latestShareSummary = ""
        }

        binding.btnShare.setOnClickListener {
            if (latestShareSummary.isEmpty()) {
                Toast.makeText(this, "Please analyze a task first before sharing.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_SUBJECT, "TaskMate Priority Summary")
                putExtra(Intent.EXTRA_TEXT, latestShareSummary)
            }
            startActivity(Intent.createChooser(sendIntent, "Share result via"))
        }
    }
}