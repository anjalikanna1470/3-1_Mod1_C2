package com.example.a3_1mod1c2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a3_1mod1c2.adapter.HistoryAdapter
import com.example.a3_1mod1c2.databinding.FragmentSecondBinding
import com.example.a3_1mod1c2.utils.HistoryManager

class SecondFragment : Fragment() {

    private var _binding: FragmentSecondBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentSecondBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)

        binding.recyclerHistory.layoutManager =
            LinearLayoutManager(requireContext())

        binding.recyclerHistory.adapter =
            HistoryAdapter(HistoryManager.historyList)

    }

    override fun onDestroyView() {

        super.onDestroyView()

        _binding = null

    }

}