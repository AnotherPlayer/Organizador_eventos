package com.example.organizador_eventos.ui.calendar

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.organizador_eventos.databinding.SheetDayEventsBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

/**
 * Hoja inferior emergente que muestra los eventos correspondientes al día seleccionado.
 */
class DayEventsBottomSheet : BottomSheetDialogFragment() {

    private var _binding: SheetDayEventsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = SheetDayEventsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
