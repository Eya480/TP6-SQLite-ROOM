package com.iset.tp5.ui.liste

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.iset.tp5.data.model.Etudiant
import com.iset.tp5.databinding.ItemEtudiantBinding

class EtudiantAdapter(private var liste: List<Etudiant>) :
    RecyclerView.Adapter<EtudiantAdapter.EtudiantViewHolder>() {

    private var onItemClick: ((Etudiant) -> Unit)? = null
    private var onItemLongClick: ((Etudiant) -> Unit)? = null
    private var onItemUpdate: ((Etudiant) -> Unit)? = null

    fun setOnItemClickListener(listener: (Etudiant) -> Unit) {
        onItemClick = listener
    }

    fun setOnItemLongClickListener(listener: (Etudiant) -> Unit) {
        onItemLongClick = listener
    }

    fun setOnItemUpdateListener(listener: (Etudiant) -> Unit) {
        onItemUpdate = listener
    }

    class EtudiantViewHolder(val binding: ItemEtudiantBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EtudiantViewHolder {
        val binding = ItemEtudiantBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EtudiantViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EtudiantViewHolder, position: Int) {
        val etu = liste[position]
        holder.binding.txtEmail.text = etu.email
        holder.binding.txtClasse.text = etu.classe

        // Clic simple
        holder.itemView.setOnClickListener {
            onItemClick?.invoke(etu)
        }

        // Clic long
        holder.itemView.setOnLongClickListener {
            onItemLongClick?.invoke(etu)
            true
        }

        // Bouton update
        holder.binding.btnUpdate.setOnClickListener {
            onItemUpdate?.invoke(etu)
        }
    }

    override fun getItemCount() = liste.size

    fun updateList(newList: List<Etudiant>) {
        liste = newList
        notifyDataSetChanged()
    }
}