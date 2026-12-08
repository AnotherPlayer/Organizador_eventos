package com.example.organizador_eventos.ui.home

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.organizador_eventos.R
import com.example.organizador_eventos.databinding.FragmentHomeBinding

/**
 * Pantalla de inicio que mostrará los eventos del día actual y de los próximos 4 días.
 */
class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentHomeBinding.bind(view)

        binding.fabAddEvent.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_addEvent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
