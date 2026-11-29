package com.jonathan.uas_nmp

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Question(
    val soal_id: Int,
    val soal: String,
    val url_gambar: String?,
    val pilihan: ArrayList<Answer>
) : Parcelable {
    override fun describeContents(): Int {
        TODO("Not yet implemented")
    }

    override fun writeToParcel(dest: Parcel, flags: Int) {
        TODO("Not yet implemented")
    }
}

@Parcelize
data class Answer(
    val pilihan_id: Int,
    val pilihan: String,
    val is_benar: Int
) : Parcelable {
    override fun describeContents(): Int {
        TODO("Not yet implemented")
    }

    override fun writeToParcel(dest: Parcel, flags: Int) {
        TODO("Not yet implemented")
    }
}