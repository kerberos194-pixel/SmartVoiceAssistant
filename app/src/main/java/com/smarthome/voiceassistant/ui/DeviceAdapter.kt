package com.smarthome.voiceassistant.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.smarthome.voiceassistant.R
import com.smarthome.voiceassistant.databinding.ItemDeviceBinding
import com.smarthome.voiceassistant.domain.model.Device

class DeviceAdapter(private val onClick: (Device) -> Unit) : ListAdapter<Device, DeviceAdapter.VH>(object : DiffUtil.ItemCallback<Device>() {
    override fun areItemsTheSame(old: Device, new: Device) = old.id == new.id
    override fun areContentsTheSame(old: Device, new: Device) = old == new
}) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(ItemDeviceBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))
    inner class VH(private val b: ItemDeviceBinding) : RecyclerView.ViewHolder(b.root) {
        init { b.root.setOnClickListener { onClick(getItem(bindingAdapterPosition)) } }
        fun bind(device: Device) {
            b.tvName.text = device.name
            b.tvStatus.text = if (device.isOn) "ON" else "OFF"
            b.tvStatus.setTextColor(b.root.context.getColor(if (device.isOn) R.color.success else R.color.gray))
        }
    }
}
