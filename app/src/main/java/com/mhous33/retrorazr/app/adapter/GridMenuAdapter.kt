package com.mhous33.retrorazr.app.adapter

import android.graphics.drawable.AnimationDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.databinding.GridMenuItemBinding

class GridMenuAdapter(private val skinManager: SkinManager, private val isSubMenuItem: Boolean) :
    ListAdapter<MenuItem, GridMenuAdapter.GridMenuItemViewHolder>(GridMenuItemDiffCallback()) {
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

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GridMenuItemViewHolder {
        val binding =
            GridMenuItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return GridMenuItemViewHolder(binding, skinManager, isSubMenuItem)
    }

    override fun onBindViewHolder(holder: GridMenuItemViewHolder, position: Int) {
        holder.bind(getItem(position), position == selectedIndex)
    }

    class GridMenuItemViewHolder(
        private val binding: GridMenuItemBinding,
        private val skinManager: SkinManager,
        private val isSubMenuItem: Boolean,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: MenuItem, isSelected: Boolean) {
            binding.skinManager = skinManager
            binding.isSubMenuItem = isSubMenuItem

            if (item.isPhantom) {
                binding.root.apply {
                    visibility = View.INVISIBLE
                    isFocusable = false
                    isClickable = false
                }
                binding.executePendingBindings()
                return
            } else {
                binding.root.apply {
                    visibility = View.VISIBLE
                    isFocusable = true
                    isClickable = true
                }
            }

            item.iconRes?.let { binding.gridMenuItemIcon.setImageResource(it) }

            if (isSelected) {
                binding.apply {
                    gridMenuItemHighlight.visibility = View.VISIBLE
                    if (
                        this@GridMenuItemViewHolder.skinManager.currentSkin.value
                            ?.technoBgVisible == true && !this@GridMenuItemViewHolder.isSubMenuItem
                    ) {
                        item.iconRes?.let { gridMenuItemIcon.setImageResource(it) }
                    } else {
                        item.highlightIconRes?.let { gridMenuItemIcon.setImageResource(it) }
                        (gridMenuItemIcon.drawable as? AnimationDrawable)?.start()
                    }
                }
            } else {
                binding.apply {
                    gridMenuItemHighlight.visibility = View.INVISIBLE
                    item.iconRes?.let { gridMenuItemIcon.setImageResource(it) }
                }
            }
            binding.executePendingBindings()
        }
    }

    class GridMenuItemDiffCallback : DiffUtil.ItemCallback<MenuItem>() {
        override fun areItemsTheSame(oldItem: MenuItem, newItem: MenuItem): Boolean =
            oldItem.labelRes == newItem.labelRes

        override fun areContentsTheSame(oldItem: MenuItem, newItem: MenuItem): Boolean =
            oldItem == newItem
    }
}
