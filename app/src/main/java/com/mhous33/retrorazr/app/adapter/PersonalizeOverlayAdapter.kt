package com.mhous33.retrorazr.app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.databinding.PersonalizeOverlayItemBinding

class PersonalizeOverlayAdapter(private val skinManager: SkinManager) :
    ListAdapter<MenuItem, PersonalizeOverlayAdapter.PersonalizeOverlayItemViewHolder>(
        PersonalizeOverlayItemDiffCallback()
    ) {
    private var selectedIndex: Int = -1

    fun setSelectedIndex(index: Int) {
        val previousIndex = selectedIndex
        selectedIndex = index
        if (previousIndex != -1) {
            notifyItemChanged(previousIndex)
        }
        if (selectedIndex != -1) {
            notifyItemChanged(selectedIndex)
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): PersonalizeOverlayItemViewHolder {
        val binding =
            PersonalizeOverlayItemBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false,
            )
        return PersonalizeOverlayItemViewHolder(binding, skinManager)
    }

    override fun onBindViewHolder(holder: PersonalizeOverlayItemViewHolder, position: Int) {
        holder.bind(getItem(position), position == selectedIndex)
    }

    class PersonalizeOverlayItemViewHolder(
        private val binding: PersonalizeOverlayItemBinding,
        private val skinManager: SkinManager,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: MenuItem, isSelected: Boolean) {
            binding.skinManager = skinManager
            binding.apply {
                item.labelRes.let {
                    personalizeOverlayItemLabel.setText(it)
                    personalizeOverlayItemLabelBorder.setText(it)
                }
                personalizeOverlayItemCheckmark.visibility =
                    if (item.isChecked) View.VISIBLE else View.INVISIBLE
            }

            if (isSelected) {
                binding.apply {
                    personalizeOverlayItemHighlight.visibility = View.VISIBLE
                    personalizeOverlayItemLabel.isSelected = true
                    personalizeOverlayItemLabelBorder.isSelected = true
                }
            } else {
                binding.apply {
                    personalizeOverlayItemHighlight.visibility = View.INVISIBLE
                    personalizeOverlayItemLabel.isSelected = false
                    personalizeOverlayItemLabelBorder.isSelected = false
                }
            }
            binding.executePendingBindings()
        }
    }

    class PersonalizeOverlayItemDiffCallback : DiffUtil.ItemCallback<MenuItem>() {
        override fun areItemsTheSame(oldItem: MenuItem, newItem: MenuItem): Boolean =
            oldItem.labelRes == newItem.labelRes

        override fun areContentsTheSame(oldItem: MenuItem, newItem: MenuItem): Boolean =
            oldItem == newItem
    }
}
