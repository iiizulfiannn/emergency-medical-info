package com.luckyfriday.medicalinfo.main

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.luckyfriday.medicalinfo.common.MedicalInfo
import com.luckyfriday.medicalinfo.R

class MedicalInfoAdapter(val listener: MedicalInfoListener) : ListAdapter<MedicalInfo, MedicalInfoAdapter.MedicalInfoViewHolder>(DiffUtilCallback()) {

    inner class MedicalInfoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(item: MedicalInfo) {
            val hospitalNameView = itemView.findViewById<TextView>(R.id.tv_hospital_name)
            val hospitalAddressView = itemView.findViewById<TextView>(R.id.tv_hospital_address)
            val hospitalPhoneNumberView = itemView.findViewById<TextView>(R.id.tv_hospital_phone_number)

            hospitalNameView.text = item.name
            hospitalAddressView.text = item.address
            hospitalPhoneNumberView.text = item.phoneNumber

            hospitalPhoneNumberView.setOnClickListener {
                listener.onPhoneNumberClicked(item.phoneNumber.toString())
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MedicalInfoViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_medical_info, parent, false)
        return MedicalInfoViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: MedicalInfoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    fun setData(data: List<MedicalInfo>) {
        submitList(data)
    }

    fun addItem(data: List<MedicalInfo>)  {
        submitList(currentList + data)
    }

}