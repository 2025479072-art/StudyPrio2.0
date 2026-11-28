package com.example.studyprio

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.studyprio.databinding.FragmentSavedBinding

class SavedFragment : Fragment() {
    private var _binding: FragmentSavedBinding? = null
    private val b get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, state: Bundle?
    ): View {
        _binding = FragmentSavedBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onResume() {
        super.onResume()
        val r = Prefs.load(requireContext())
        if (r == null) {
            b.tvEmpty.visibility = View.VISIBLE
            b.cardSaved.visibility = View.GONE
        } else {
            b.tvEmpty.visibility = View.GONE
            b.cardSaved.visibility = View.VISIBLE
            b.tvSaved.text = "Task: ${r.task}\n" +
                    "Days left: ${r.days}\n" +
                    "Estimated hours: ${r.hours}\n" +
                    "Difficulty: ${r.difficulty}\n" +
                    "Priority: ${r.level}\n" +
                    "Hours per day: %.1f".format(r.hoursPerDay)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

