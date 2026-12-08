package com.example.organizador_eventos.ui.dialogs

import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import com.example.organizador_eventos.databinding.DialogConfirmExitBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * Diálogo modal de confirmación antes de cerrar la aplicación.
 */
class ExitConfirmationDialogFragment : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val binding = DialogConfirmExitBinding.inflate(layoutInflater)

        binding.btnConfirmExit.setOnClickListener {
            dismiss()
            requireActivity().finishAffinity()
        }

        binding.btnCancelExit.setOnClickListener {
            dismiss()
        }

        return MaterialAlertDialogBuilder(requireContext())
            .setView(binding.root)
            .create()
    }
}
