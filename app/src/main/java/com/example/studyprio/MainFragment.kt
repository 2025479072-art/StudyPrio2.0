package com.example.studyprio

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.studyprio.databinding.FragmentMainBinding

class MainFragment : Fragment() {
    private var _binding: FragmentMainBinding? = null
    private val b get() = _binding!!
    private var shareText: String? = null
    private var defaultAdviceColor = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, state: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, state: Bundle?) {
        defaultAdviceColor = b.tvAdvice.currentTextColor
        b.tvHours.text = getString(R.string.label_hours, b.sliderHours.value.toInt())
        b.sliderHours.addOnChangeListener { _, value, _ ->
            b.tvHours.text = getString(R.string.label_hours, value.toInt())
        }
        b.btnCalculate.setOnClickListener { calculate() }
        b.btnShare.setOnClickListener { share() }
    }

    private fun calculate() {
        val task = b.etTask.text?.toString().orEmpty().trim()
        val daysText = b.etDays.text?.toString().orEmpty()

        val taskError = InputValidator.taskError(task)
        val daysError = InputValidator.daysError(daysText)
        b.tilTask.error = taskError
        b.tilDays.error = daysError

        val difficulty = when (b.rgDifficulty.checkedRadioButtonId) {
            R.id.rbEasy -> Difficulty.EASY
            R.id.rbMedium -> Difficulty.MEDIUM
            R.id.rbHard -> Difficulty.HARD
            else -> null
        }
        if (difficulty == null) {
            Toast.makeText(requireContext(), "Choose a difficulty level.", Toast.LENGTH_SHORT).show()
        }
        if (taskError != null || daysError != null || difficulty == null) {
            b.cardResult.visibility = View.GONE
            shareText = null
            return
        }

        val days = daysText.trim().toInt()
        val hours = b.sliderHours.value.toInt()
        val result = PriorityCalculator.calculate(days, hours, difficulty)

        b.tvPriority.text = getString(R.string.result_priority, result.level)
        b.tvHoursPerDay.text = getString(R.string.result_hours, result.hoursPerDay)
        b.tvAdvice.text = result.advice
        b.tvAdvice.setTextColor(
            if (result.atRisk) ContextCompat.getColor(requireContext(), R.color.risk_red)
            else defaultAdviceColor
        )
        b.cardResult.visibility = View.VISIBLE

        Prefs.save(
            requireContext(),
            SavedRecord(task, days, hours, difficulty.label, result.level, result.hoursPerDay)
        )
        shareText = "%s: %s priority, %.1f hrs/day for %d days"
            .format(task, result.level, result.hoursPerDay, days)
    }

    private fun share() {
        val text = shareText ?: return
        val send = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, text)
        }
        startActivity(Intent.createChooser(send, getString(R.string.btn_share)))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

