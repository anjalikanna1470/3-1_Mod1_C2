package com.example.a3_1mod1c2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.a3_1mod1c2.databinding.FragmentFirstBinding
import com.example.a3_1mod1c2.model.HistoryItem
import com.example.a3_1mod1c2.repository.EvaluationRepository
import com.example.a3_1mod1c2.utils.HistoryManager
import kotlinx.coroutines.launch

class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!

    private val repository = EvaluationRepository()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnGenerate.setOnClickListener {

            val prompt = binding.etPrompt.text.toString().trim()

            if (prompt.isEmpty()) {

                Toast.makeText(
                    requireContext(),
                    "Enter Prompt",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            generate(prompt)
        }
    }

    private fun generate(prompt: String) {

        binding.progressBar.visibility = View.VISIBLE

        lifecycleScope.launch {

            try {

                val response = repository.generate(prompt)

                binding.progressBar.visibility = View.GONE

                if (response.isSuccessful && response.body() != null) {

                    val result = response.body()!!

                    // Display Output
                    binding.tvOutput.text = result.generated_text

                    binding.tvAccuracy.text =
                        "Accuracy : ${result.accuracy}"

                    binding.tvCoherence.text =
                        "Coherence : ${result.coherence}"

                    binding.tvPerplexity.text =
                        "Perplexity : ${result.perplexity}"

                    binding.tvOverall.text =
                        "Overall : ${result.overall}"

                    // Save to History
                    HistoryManager.historyList.add(
                        HistoryItem(
                            prompt = prompt,
                            generatedText = result.generated_text,
                            accuracy = result.accuracy,
                            coherence = result.coherence,
                            perplexity = result.perplexity,
                            overall = result.overall
                        )
                    )

                } else {

                    Toast.makeText(
                        requireContext(),
                        "Server Error",
                        Toast.LENGTH_SHORT
                    ).show()

                }

            } catch (e: Exception) {

                binding.progressBar.visibility = View.GONE

                Toast.makeText(
                    requireContext(),
                    e.localizedMessage,
                    Toast.LENGTH_LONG
                ).show()

            }

        }

    }

    override fun onDestroyView() {

        super.onDestroyView()

        _binding = null

    }

}