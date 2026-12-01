package com.example.kt01_donhangdouong
fun String.chuanHoaTien_2341(): String{
    return trim()
}
fun String.vietTatTen_2341(): String{
    if (isBlank()) return ""
    return trim().split(Regex("\\s+"))
        .joinToString(""){it.first().uppercase()}
}