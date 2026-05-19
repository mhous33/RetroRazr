package com.mhous33.retrorazr.app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.databinding.KeyMenuItemBinding

class KeyMenuAdapter(private val skinManager: SkinManager) :
    ListAdapter<MenuItem, KeyMenuAdapter.KeyMenuItemViewHolder>(KeyMenuItemDiffCallback()) {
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

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KeyMenuItemViewHolder {
        val binding = KeyMenuItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return KeyMenuItemViewHolder(binding, skinManager)
    }

    override fun onBindViewHolder(holder: KeyMenuItemViewHolder, position: Int) {
        holder.bind(getItem(position), position == selectedIndex)
    }

    class KeyMenuItemViewHolder(
        private val binding: KeyMenuItemBinding,
        private val skinManager: SkinManager,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: MenuItem, isSelected: Boolean) {
            binding.skinManager = skinManager
            binding.apply {
                if (item.labelString != null) {
                    keyMenuItemLabel.text = item.labelString
                    keyMenuItemLabelBorder.text = item.labelString
                } else {
                    item.labelRes.let {
                        keyMenuItemLabel.setText(it)
                        keyMenuItemLabelBorder.setText(it)
                    }
                }
                keyMenuItemCheckmark.visibility =
                    if (item.isChecked) View.VISIBLE else View.INVISIBLE

                if (item.iconDrawable != null) {
                    keyMenuItemIcon.setImageDrawable(item.iconDrawable)
                } else {
                    item.iconRes?.let { keyMenuItemIcon.setImageResource(it) }
                }
            }

            if (isSelected) {
                binding.apply {
                    keyMenuItemHighlight.visibility = View.VISIBLE
                    keyMenuItemLabel.isSelected = true
                    keyMenuItemLabelBorder.isSelected = true
                }
            } else {
                binding.apply {
                    keyMenuItemHighlight.visibility = View.INVISIBLE
                    keyMenuItemLabel.isSelected = false
                    keyMenuItemLabelBorder.isSelected = false
                }
            }
            binding.executePendingBindings()
        }
    }

    class KeyMenuItemDiffCallback : DiffUtil.ItemCallback<MenuItem>() {
        override fun areItemsTheSame(oldItem: MenuItem, newItem: MenuItem): Boolean =
            oldItem.valueString == newItem.valueString

        override fun areContentsTheSame(oldItem: MenuItem, newItem: MenuItem): Boolean =
            oldItem == newItem
    }
}
