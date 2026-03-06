package com.example.sof3041final;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    List<SinhVien> listsv = new ArrayList<>();

    public boolean UpdateSinhVien(SinhVien sv,String TenMoi,int TuoiMoi,float DiemTrungBinhMoi, int KyHocMoi,String ChuyenNganhMoi){
        if(TenMoi == null || TenMoi.isEmpty()) throw new IllegalArgumentException("khong de trong ten");
        if(ChuyenNganhMoi == null || ChuyenNganhMoi.isEmpty()) throw new IllegalArgumentException("khong de trong chuyen nganh");
        if(DiemTrungBinhMoi < 0 || DiemTrungBinhMoi > 10) throw new IllegalArgumentException("diem khong hop le");
        sv.setTen(TenMoi);
        sv.setTuoi(TuoiMoi);
        sv.setKyHoc(KyHocMoi);
        sv.setChuyenNganh(ChuyenNganhMoi);
        return true;
    }
    public String addSinhVien(SinhVien sv) {
        // 1. Kiểm tra đối tượng null
        if (sv == null) {
            return "Đối tượng không hợp lệ";
        }
        // 2. Kiểm tra trùng mã sinh viên (Rất quan trọng khi THÊM)
        for (SinhVien item : listsv) {
            if (item.getMaSV().equalsIgnoreCase(sv.getMaSV())) {
                throw new IllegalArgumentException("Mã sinh viên đã tồn tại!");
            }
        }
        listsv.add(sv);
        return "Thêm thành công";
    }
    public List<SinhVien> getAll() {
        return listsv;
    }
}
