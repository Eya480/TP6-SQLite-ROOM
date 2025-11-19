package com.iset.tp5.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.iset.tp5.EtudiantApplication
import com.iset.tp5.databinding.FragmentDetailEtudiantBinding
import com.iset.tp5.viewModel.EtudiantViewModel
import com.iset.tp5.viewModel.EtudiantViewModelFactory
import kotlinx.coroutines.launch

class DetailEtudiantFragment : Fragment() {

    private var _binding: FragmentDetailEtudiantBinding? = null
    private val binding get() = _binding!!

    // ViewModel avec Factory
    private val etudiantViewModel: EtudiantViewModel by activityViewModels {
        val app = requireActivity().application as EtudiantApplication
        EtudiantViewModelFactory(app.repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailEtudiantBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val idEtudiant = arguments?.getInt("idEtudiant") ?: return

        // Récupérer l'étudiant depuis la base de données
        lifecycleScope.launch {
            val etudiant = etudiantViewModel.getEtudiantById(idEtudiant)

            if (etudiant != null) {
                binding.txtNom.text = "ID : ${etudiant.id}"
                binding.txtEmail.text = "Email : ${etudiant.email}"
                binding.txtClasse.text = "Classe : ${etudiant.classe}"
            } else {
                binding.txtNom.text = "Étudiant non trouvé"
                binding.txtEmail.text = ""
                binding.txtClasse.text = ""
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}