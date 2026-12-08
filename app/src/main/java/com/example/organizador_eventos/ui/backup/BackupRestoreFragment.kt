package com.example.organizador_eventos.ui.backup

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.organizador_eventos.R
import com.example.organizador_eventos.databinding.FragmentBackupRestoreBinding

/**
 * Pantalla unificada para respaldar y restaurar datos en Google Drive o Dropbox.
 */
class BackupRestoreFragment : Fragment(R.layout.fragment_backup_restore) {

    private var _binding: FragmentBackupRestoreBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentBackupRestoreBinding.bind(view)

        val mode = arguments?.getString("initialMode") ?: "UPLOAD"
        binding.tvBackupMode.setText(
            if (mode == "RESTORE") R.string.title_restore else R.string.title_backup
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
