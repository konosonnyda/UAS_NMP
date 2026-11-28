package com.jonathan.uas_nmp

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Quiz(
    val id: Int,
    val title: String,
    val category: String,
    var difficulty: String,
    var image: String,

) : Parcelable {

//    override fun toString() = soal

    override fun describeContents(): Int {
        return 0
    }

    override fun writeToParcel(dest: Parcel, flags: Int)
    {
        // Implementasi Parcelable ditangani oleh @Parcelize
    }


}