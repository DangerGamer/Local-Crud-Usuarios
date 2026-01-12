package com.dm.localcrudusuarios.domain.model

import android.os.Parcel
import android.os.Parcelable

data class CitaModel (
    val ci_id: Int,
    val ci_titulo: String,
    val ci_descrip: String,
    val ci_fecha: String,
    val ci_lugar: String,
    val ci_usuario: Int
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readInt()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(ci_id)
        parcel.writeString(ci_titulo)
        parcel.writeString(ci_descrip)
        parcel.writeString(ci_fecha)
        parcel.writeString(ci_lugar)
        parcel.writeInt(ci_usuario)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<CitaModel> {
        override fun createFromParcel(parcel: Parcel): CitaModel {
            return CitaModel(parcel)
        }

        override fun newArray(size: Int): Array<CitaModel?> {
            return arrayOfNulls(size)
        }
    }
}