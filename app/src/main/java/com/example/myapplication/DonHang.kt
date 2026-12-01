package com.example.myapplication

import java.util.Locale

data class DonHang(
    val maDon_2229: String,
    val tenKhach_2229: String,
    val soLuong_2229: Int,
    val tenVietTat_2229: String,
    val nhomPhanLoai_2229: String
)

fun String.chuanHoaTen_2229(): String = this.trim()

fun String.vietTatTen_2229(): String {
    val tenDaTrim = this.trim()
    if (tenDaTrim.isEmpty()) return ""
    return tenDaTrim.split(Regex("\\s+"))
        .filter { it.isNotEmpty() }
        .joinToString("") { it.first().uppercase() }
}

object QuyTacDon_2229 {
    fun taoMaDon_2229(soThuTu: Int): String = "D$soThuTu"

    fun phanLoai_2229(soLuong: Int): String = when (soLuong) {
        in 1..3 -> "Đơn nhỏ"
        in 4..6 -> "Đơn vừa"
        in 7..9 -> "Đơn lớn"
        else -> "Không hợp lệ"
    }
}

fun tinhTienGoc_2229(soLuong: Int): Int = soLuong * 10_000

fun dinhDangTien_2229(soTien: Int): String {
    return String.format(Locale.US, "%,d", soTien).replace(',', '.') + "đ"
}