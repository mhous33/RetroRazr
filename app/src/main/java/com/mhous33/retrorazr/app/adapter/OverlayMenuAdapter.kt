package com.mhous33.retrorazr.app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.databinding.OverlayMenuItemBinding

class OverlayMenuAdapter(private val skinManager: SkinManager) :
    ListAdapter<MenuItem, OverlayMenuAdapter.OverlayMenuItemViewHolder>(
        OverlayMenuItemDiffCallback()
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

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OverlayMenuItemViewHolder {
        val binding =
            OverlayMenuItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OverlayMenuItemViewHolder(binding, skinManager)
    }

    override fun onBindViewHolder(holder: OverlayMenuItemViewHolder, position: Int) {
        holder.bind(getItem(position), position == selectedIndex)
    }

    class OverlayMenuItemViewHolder(
        private val binding: OverlayMenuItemBinding,
        private val skinManager: SkinManager,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: MenuItem, isSelected: Boolean) {
            binding.skinManager = skinManager
            binding.apply {
                item.iconRes?.let { overlayMenuItemIcon.setImageResource(it) }
                item.labelRes.let {
                    overlayMenuItemLabel.setText(it)
                    overlayMenuItemLabelBorder.setText(it)
                }
            }

            if (isSelected) {
                binding.apply {
                    overlayMenuItemHighlight.visibility = View.VISIBLE
                    overlayMenuItemLabel.isSelected = true
                    overlayMenuItemLabelBorder.isSelected = true
                }
            } else {
                binding.apply {
                    overlayMenuItemHighlight.visibility = View.INVISIBLE
                    overlayMenuItemLabel.isSelected = false
                    overlayMenuItemLabelBorder.isSelected = false
                }
            }
            binding.executePendingBindings()
        }
    }

    class OverlayMenuItemDiffCallback : DiffUtil.ItemCallback<MenuItem>() {
        override fun areItemsTheSame(oldItem: MenuItem, newItem: MenuItem): Boolean =
            oldItem.labelRes == newItem.labelRes

        override fun areContentsTheSame(oldItem: MenuItem, newItem: MenuItem): Boolean =
            oldItem == newItem
    }
}
