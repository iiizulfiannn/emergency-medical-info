package com.luckyfriday.medicalinfo.main

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.luckyfriday.medicalinfo.R
import com.luckyfriday.medicalinfo.common.MedicalInfo
import androidx.core.net.toUri

class MainFragment : Fragment(), MedicalInfoListener {
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var rvMedicalInfo : RecyclerView
    private lateinit var fabAddData : FloatingActionButton
    private lateinit var adapter : MedicalInfoAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_main, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initViews()
        initMedicalInfoList()
        getDataFromInputFragment()
        fabAddData.setOnClickListener {
            val bundle = bundleOf("medicalInfoData" to adapter.currentList.toTypedArray())
            findNavController().navigate(R.id.action_mainFragment_to_inputFragment, bundle)
        }
    }

    private fun initViews() {
        view?.let {
            rvMedicalInfo = it.findViewById(R.id.rv_medical_info)
            fabAddData = it.findViewById(R.id.fab_add_data)
            adapter = MedicalInfoAdapter(this)
        }
    }

    private fun initMedicalInfoList() {
        rvMedicalInfo.layoutManager = LinearLayoutManager(context)
        rvMedicalInfo.adapter = adapter
        adapter.setData(generateDummyData())
    }

    private fun getDataFromInputFragment() {
        findNavController().currentBackStackEntry?.savedStateHandle?.getLiveData<List<MedicalInfo>>("resultKey")
            ?.observe(viewLifecycleOwner) { result ->
                adapter.setData(result)
            }
    }

    private fun generateDummyData(): List<MedicalInfo> {
        return listOf(
            MedicalInfo(
                name = "Hospital",
                address = "Jl. Sudirman111 Gg. Lestarti No. 32, RT 05 / RW 100, Pontianak, Kalbar",
                phoneNumber = "+6289671578276"
            ),
            MedicalInfo(
                name = "Hospital",
                address = "Jl. Sudirman222 Gg. Lestarti No. 32, RT 05 / RW 100, Pontianak, Kalbar",
                phoneNumber = "+6289671578276"
            ),
        )
    }

    override fun onPhoneNumberClicked(phoneNumber: String) {
        val intent = Intent(Intent.ACTION_DIAL)
        intent.data = "tel:$phoneNumber".toUri()
        startActivity(intent)
    }
}