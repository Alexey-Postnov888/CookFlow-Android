package ru.alexeypostnov.cookflow.core.data.model

import com.google.gson.annotations.SerializedName

data class CookFlowResponse(
    @SerializedName("success")
    val success: Boolean,
    @SerializedName("message")
    val message: String
)
