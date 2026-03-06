package com.example.sof3041final;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    SinhVienService sinhVienService = new SinhVienService();

    @Test
    void testUpdateHopLe() {
        SinhVien sv = new SinhVien("SV01", "An", 20, 8.5f, 1, "PTPM");
        assertTrue(sinhVienService.UpdateSinhVien(sv, "Bình", 10,9.5f,2,"PTPM"));
    }

    @Test
    void testUpdateDiemBienDuoi() { // 0 điểm
        SinhVien sv = new SinhVien("SV01", "An", 20, 8.5f, 1, "PTPM");
        assertTrue(sinhVienService.UpdateSinhVien(sv, "An", 10,0,1,"PTPM"));
    }

    @Test
    void testUpdateDiemQuaTai() { // 11 điểm -> Mong đợi ngoại lệ
        SinhVien sv = new SinhVien("SV01", "An", 20, 8.5f, 1, "PTPM");
        assertThrows(IllegalArgumentException.class, () -> sinhVienService.UpdateSinhVien(sv, "An", 15,11,1,"PTPM"));
    }

    SinhVienService service;

    @BeforeEach
    void setUp() {
        service = new SinhVienService();
    }

    // 1. Thêm thành công (Happy Case)
    @Test
    void testAddThanhCong() {
        SinhVien sv = new SinhVien("SV01", "Nguyen Van A", 19, 8.0f, 1, "PTPM");
        assertEquals("Thêm thành công", service.addSinhVien(sv));
        assertEquals(1, service.getAll().size());
    }

    // 2. Thêm trùng mã (Mã SV01 đã có)
    @Test
    void testAddTrungMa() {
        SinhVien sv1 = new SinhVien("SV01", "Nguyen Van A", 19, 8.0f, 1, "PTPM");
        service.addSinhVien(sv1);

        SinhVien sv2 = new SinhVien("SV01", "Tran Van B", 20, 7.0f, 2, "WEB");
        assertThrows(IllegalArgumentException.class, () -> service.addSinhVien(sv2));
    }

    // 3. Kiểm tra biên: Tuổi nhỏ nhất (18)
    @Test
    void testAddTuoiBienDuoi() {
        SinhVien sv = new SinhVien("SV02", "An", 18, 5.0f, 1, "PTPM");
        assertDoesNotThrow(() -> service.addSinhVien(sv));
    }

    // 4. Kiểm tra biên: Tuổi lớn nhất (100)
    @Test
    void testAddTuoiBienTren() {
        SinhVien sv = new SinhVien("SV03", "Ong Ba", 100, 9.0f, 5, "PTPM");
        assertDoesNotThrow(() -> service.addSinhVien(sv));
    }

    // 5. Kiểm tra tên trống (Sử dụng lỗi từ Constructor)
    @Test
    void testAddTenTrong() {
        assertThrows(IllegalArgumentException.class, () -> {
            new SinhVien("SV04", "", 20, 5.0f, 1, "CNTT");
        });
    }

    // 6. Kiểm tra điểm trung bình ngoài khoảng (Ví dụ 11 điểm)
    @Test
    void testAddDiemQuaTai() {
        // Giả sử bạn đã thêm logic check điểm trong Constructor tương tự tuổi
        assertThrows(IllegalArgumentException.class, () -> {
            new SinhVien("SV05", "Binh", 20, 11.0f, 1, "CNTT");
        });
    }
}