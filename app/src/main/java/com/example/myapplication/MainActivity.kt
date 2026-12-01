package com.example.kt01_2229

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var edtMaQuay: EditText
    private lateinit var edtTenKhach: EditText
    private lateinit var edtSoLuong: EditText
    private lateinit var btnThem: Button
    private lateinit var txtDangChon: TextView
    private lateinit var rvDon: RecyclerView

    private val dsDon_2229 = mutableListOf<DonHang>()
    private lateinit var adapter_2229: DonHangAdapter

    private var demThuTu_2229 = 0
    private var maDonDangChon_2229: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtTenKhach = findViewById(R.id.edtTenKhach)
        edtSoLuong = findViewById(R.id.edtSoLuong)
        btnThem = findViewById(R.id.btnThem)
        txtDangChon = findViewById(R.id.txtDangChon)
        rvDon = findViewById(R.id.rvDon)

        adapter_2229 = DonHangAdapter(dsDon_2229) { maDon ->
            xuLyChonDon_2229(maDon)
        }

        rvDon.layoutManager = LinearLayoutManager(this)
        rvDon.adapter = adapter_2229

        btnThem.setOnClickListener {
            themDon_2229()
        }
    }

    private fun themDon_2229() {
        edtTenKhach.error = null
        edtSoLuong.error = null

        val tenChuan = edtTenKhach.text.toString().chuanHoaTen_2229()
        if (tenChuan.length !in 2..40) {
            edtTenKhach.error = "Tên khách phải dài từ 2 đến 40 ký tự"
            edtTenKhach.requestFocus()
            return
        }

        val soLuongNhap = edtSoLuong.text.toString().trim()
        val soLuong = soLuongNhap.toIntOrNull()
        if (soLuong == null) {
            edtSoLuong.error = "Số ly phải là số nguyên từ 1 đến 9"
            edtSoLuong.requestFocus()
            return
        }

        val nhomPhanLoai = QuyTacDon_2229.phanLoai_2229(soLuong)
        if (nhomPhanLoai == "Không hợp lệ") {
            edtSoLuong.error = "Số ly phải từ 1 đến 9"
            edtSoLuong.requestFocus()
            return
        }

        demThuTu_2229++
        val maDon = QuyTacDon_2229.taoMaDon_2229(demThuTu_2229)
        val tenVietTat = tenChuan.vietTatTen_2229()

        val donMoi = DonHang(
            maDon_2229 = maDon,
            tenKhach_2229 = tenChuan,
            soLuong_2229 = soLuong,
            tenVietTat_2229 = tenVietTat,
            nhomPhanLoai_2229 = nhomPhanLoai
        )

        dsDon_2229.add(donMoi)
        adapter_2229.notifyItemInserted(dsDon_2229.size - 1)

        edtTenKhach.text.clear()
        edtSoLuong.text.clear()
        edtTenKhach.requestFocus()
    }

    private fun xuLyChonDon_2229(maDon: String) {
        val don = dsDon_2229.find { it.maDon_2229 == maDon } ?: return
        maDonDangChon_2229 = don.maDon_2229

        val tienGoc = dinhDangTien_2229(tinhTienGoc_2229(don.soLuong_2229))
        txtDangChon.text =
            "Đang chọn: ${don.maDon_2229} · ${don.tenKhach_2229} (${don.tenVietTat_2229}) · ${don.soLuong_2229} ly · ${don.nhomPhanLoai_2229} · $tienGoc"

        hienThiDialogChiTiet_2229(don)
    }

    private fun hienThiDialogChiTiet_2229(don: DonHang) {
        val tienGoc = dinhDangTien_2229(tinhTienGoc_2229(don.soLuong_2229))
        val noiDung = """
            Mã đơn: ${don.maDon_2229}
            Tên đầy đủ: ${don.tenKhach_2229}
            Tên viết tắt: ${don.tenVietTat_2229}
            Số lượng ban đầu: ${don.soLuong_2229} ly
            Nhóm phân loại: ${don.nhomPhanLoai_2229}
            Tiền gốc: $tienGoc
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Chi tiết đơn hàng ${don.maDon_2229}")
            .setMessage(noiDung)
            .setPositiveButton("Đóng", null)
            .show()
    }
}