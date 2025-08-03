package com.luckyfriday.medicalinfo.main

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

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [MainFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class MainFragment : Fragment() {
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var rvMedicalInfo : RecyclerView
    private lateinit var fabAddData : FloatingActionButton
    private lateinit var adapter : MedicalInfoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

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
            adapter = MedicalInfoAdapter()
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

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment MainFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            MainFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}