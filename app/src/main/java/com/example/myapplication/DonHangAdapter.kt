package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DonHangAdapter(
    private val dsDon: List<DonHang>,
    private val onChonDon: (String) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.DonHangViewHolder>() {

    class DonHangViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvDongChinh: TextView = itemView.findViewById(R.id.tvDongChinh)
        val tvDongPhu: TextView = itemView.findViewById(R.id.tvDongPhu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DonHangViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_don_hang, parent, false)
        return DonHangViewHolder(view)
    }

    override fun onBindViewHolder(holder: DonHangViewHolder, position: Int) {
        val don = dsDon[position]
        val tienGoc = dinhDangTien_2229(tinhTienGoc_2229(don.soLuong_2229))

        holder.tvDongChinh.text =
            "${don.maDon_2229} · ${don.tenKhach_2229} · ${don.soLuong_2229} ly · $tienGoc"
        holder.tvDongPhu.text =
            "Viết tắt: ${don.tenVietTat_2229} | Nhóm: ${don.nhomPhanLoai_2229}"

        holder.itemView.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                onChonDon(dsDon[pos].maDon_2229)
            }
        }
    }

    override fun getItemCount(): Int = dsDon.size
}