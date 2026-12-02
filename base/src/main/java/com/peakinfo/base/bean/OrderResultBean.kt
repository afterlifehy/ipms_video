package com.peakinfo.base.bean

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

data class OrderResultBean(
    val result: List<OrderBean>
)

@Parcelize
data class OrderBean(
    val amount: String,
    val carLicense: String,
    val carColor:String,
    var duration: String,
    var duration2: String,
    val endTime: String,
    val hasPayed: String,
    val orderNo: String,
    val parkingNo: String,
    val startTime: String,
    val streetName: String,
    val paidAmount: String,
    val orderType:String?
) : Parcelable {
    init {
        if (duration2.isEmpty()) {
            duration2 = "0"
        }
    }
}