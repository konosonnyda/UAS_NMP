package com.jonathan.uas_nmp

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Quiz(
    val id: Int,
    var namaAnime: String,
    var difficulty: String,
    var soal: String,
    var gambarSoal: Int,
    var jawaban: String,
    var pilihanJawaban: ArrayList<String>
) : Parcelable {

    override fun toString() = soal

    override fun describeContents(): Int {
        return 0
    }

    override fun writeToParcel(dest: Parcel, flags: Int)
    {
        // Implementasi Parcelable ditangani oleh @Parcelize
    }
}