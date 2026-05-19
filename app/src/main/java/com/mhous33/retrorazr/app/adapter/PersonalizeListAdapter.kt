package com.mhous33.retrorazr.app.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.databinding.PersonalizeListItemBinding

class PersonalizeListAdapter(private val skinManager: SkinManager) :
    ListAdapter<MenuItem, PersonalizeListAdapter.PersonalizeListItemViewHolder>(
        PersonalizeListItemDiffCallback()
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
    ): PersonalizeListItemViewHolder {
        val binding =
            PersonalizeListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PersonalizeListItemViewHolder(binding, skinManager)
    }

    override fun onBindViewHolder(holder: PersonalizeListItemViewHolder, position: Int) {
        holder.bind(getItem(position), position == selectedIndex)
    }

    class PersonalizeListItemViewHolder(
        private val binding: PersonalizeListItemBinding,
        private val skinManager: SkinManager,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: MenuItem, isSelected: Boolean) {
            binding.skinManager = skinManager
            binding.apply {
                item.labelRes.let {
                    personalizeListItemLabel.setText(it)
                    personalizeListItemLabelBorder.setText(it)
                }
                if (item.valueString != null) {
                    personalizeListItemValue.text = item.valueString
                    personalizeListItemValueBorder.text = item.valueString
                } else {
                    item.valueRes?.let {
                        personalizeListItemValue.setText(it)
                        personalizeListItemValueBorder.setText(it)
                    }
                }
                val hasValue = item.valueRes != null || item.valueString != null
                personalizeListItemColon.isVisible = hasValue
                personalizeListItemColonBorder.isVisible = hasValue
                personalizeListItemValue.isVisible = hasValue
                personalizeListItemValueBorder.isVisible = hasValue
            }

            if (isSelected) {
                binding.apply {
                    personalizeListItemHighlight.visibility = View.VISIBLE
                    personalizeListItemLabel.isSelected = true
                    personalizeListItemLabelBorder.isSelected = true
                    personalizeListItemColon.isSelected = true
                    personalizeListItemColonBorder.isSelected = true
                    personalizeListItemValue.isSelected = true
                    personalizeListItemValueBorder.isSelected = true
                }
            } else {
                binding.apply {
                    personalizeListItemHighlight.visibility = View.INVISIBLE
                    personalizeListItemLabel.isSelected = false
                    personalizeListItemLabelBorder.isSelected = false
                    personalizeListItemColon.isSelected = false
                    personalizeListItemColonBorder.isSelected = false
                    personalizeListItemValue.isSelected = false
                    personalizeListItemValueBorder.isSelected = false
                }
            }
            binding.executePendingBindings()
        }
    }

    class PersonalizeListItemDiffCallback : DiffUtil.ItemCallback<MenuItem>() {
        override fun areItemsTheSame(oldItem: MenuItem, newItem: MenuItem): Boolean =
            oldItem.labelRes == newItem.labelRes

        override fun areContentsTheSame(oldItem: MenuItem, newItem: MenuItem): Boolean =
            oldItem == newItem
    }
}
