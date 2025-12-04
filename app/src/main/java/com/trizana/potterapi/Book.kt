package com.trizana.potterapi

import android.os.Parcelable
import android.service.quicksettings.Tile
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class Book(
    val title: String?,
    val subTile: String?,
    val releaseDate: String?,
    @SerializedName("cover")
    val coverUrl: String?,
    val description: String?,
    val pages: Int?

) : Parcelable
