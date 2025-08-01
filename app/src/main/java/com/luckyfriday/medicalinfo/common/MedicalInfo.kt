package com.luckyfriday.medicalinfo.common

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.util.UUID

@Parcelize
data class MedicalInfo(
    val id: String = UUID.randomUUID().toString(),
    val name: String = "Hospital",
    val address: String = "Jl. Sudirman Gg. Lestarti No. 32, RT 05 / RW 100, Pontianak, Kalbar",
    val phoneNumber: String = "+6289671578276"
) : Parcelable
