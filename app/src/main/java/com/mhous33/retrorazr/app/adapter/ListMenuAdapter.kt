package com.mhous33.retrorazr.app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.databinding.ListMenuItemBinding

class ListMenuAdapter(private val skinManager: SkinManager) :
    ListAdapter<MenuItem, ListMenuAdapter.ListMenuItemViewHolder>(ListMenuItemDiffCallback()) {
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

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListMenuItemViewHolder {
        val binding =
            ListMenuItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ListMenuItemViewHolder(binding, skinManager)
    }

    override fun onBindViewHolder(holder: ListMenuItemViewHolder, position: Int) {
        holder.bind(getItem(position), position == selectedIndex)
    }

    class ListMenuItemViewHolder(
        private val binding: ListMenuItemBinding,
        private val skinManager: SkinManager,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: MenuItem, isSelected: Boolean) {
            binding.skinManager = skinManager
            binding.apply {
                if (item.iconDrawable != null) {
                    listMenuItemIcon.setImageDrawable(item.iconDrawable)
                } else {
                    item.iconRes?.let { listMenuItemIcon.setImageResource(it) }
                }
                if (item.labelString != null) {
                    listMenuItemLabel.text = item.labelString
                    listMenuItemLabelBorder.text = item.labelString
                } else {
                    item.labelRes.let {
                        listMenuItemLabel.setText(it)
                        listMenuItemLabelBorder.setText(it)
                    }
                }
            }

            if (isSelected) {
                binding.apply {
                    listMenuItemHighlight.visibility = View.VISIBLE
                    listMenuItemLabel.isSelected = true
                    listMenuItemLabelBorder.isSelected = true
                }
            } else {
                binding.apply {
                    listMenuItemHighlight.visibility = View.INVISIBLE
                    listMenuItemLabel.isSelected = false
                    listMenuItemLabelBorder.isSelected = false
                }
            }
            binding.executePendingBindings()
        }
    }

    class ListMenuItemDiffCallback : DiffUtil.ItemCallback<MenuItem>() {
        override fun areItemsTheSame(oldItem: MenuItem, newItem: MenuItem): Boolean =
            oldItem.labelRes == newItem.labelRes && oldItem.labelString == newItem.labelString

        override fun areContentsTheSame(oldItem: MenuItem, newItem: MenuItem): Boolean =
            oldItem == newItem
    }
}
