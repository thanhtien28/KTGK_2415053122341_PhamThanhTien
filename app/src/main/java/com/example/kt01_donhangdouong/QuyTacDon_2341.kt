package com.example.kt01_donhangdouong
object QuyTacDon_2341{
    fun taoMaDon_2341(soThuTu: Int):String{
        return "D$soThuTu"
    }
    fun phanLoai_2341(soLuong: Int):String{
        return when (soLuong){
            in 1..3->"Don nho"
            in 4..6->"Don vua"
            in 7..9->"Don lon"
            else -> "khong hop le"
        }
    }
}