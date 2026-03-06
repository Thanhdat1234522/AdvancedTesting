package com.example.sof3041final;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhDoTuoiTest {
    TinhDoTuoi tinhDoTuoi = new TinhDoTuoi();

    @Test
    void ChuaThieuNienBienDuoi(){
        assertEquals("chua thanh nien",tinhDoTuoi.tinhtuoi(0));
    }
    @Test
    void ChuaThieuNienBienTren(){
        assertEquals("chua thanh nien",tinhDoTuoi.tinhtuoi(17));
    }
    @Test
    void ThanhNienBienDuoi1(){
        assertEquals("thanh nien",tinhDoTuoi.tinhtuoi(18));
    }
    @Test
    void ThanhNienBienTren(){
        assertEquals("thanh nien",tinhDoTuoi.tinhtuoi(29));
    }
    @Test
    void TruongThanhBienDuoi(){
        assertEquals("truong thanh",tinhDoTuoi.tinhtuoi(30));
    }
    @Test
    void TruongThanhBienTren(){
        assertEquals("truong thanh",tinhDoTuoi.tinhtuoi(60));
    }
    @Test
    void TuoiKhongHopLe(){
        assertEquals("khong hop le",tinhDoTuoi.tinhtuoi(-1));
    }
}