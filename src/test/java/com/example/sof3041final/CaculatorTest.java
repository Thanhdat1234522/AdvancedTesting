package com.example.sof3041final;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CaculatorTest {
    Caculator caculator = new Caculator();

    @Test
    void tinhtongbentren(){
        assertEquals(1,caculator.tinhTong(new int[]{1}));
    }
    @Test
    void tinhtongbenduoi(){
        assertEquals(1000,caculator.tinhTong(new int[]{1000}));
    }
    @Test
    void tinhtongtrongkhoang1(){
        assertEquals(2,caculator.tinhTong(new int[]{2}));
    }
    @Test
    void tinhtongtrongkhoang2(){
        assertEquals(999,caculator.tinhTong(new int[]{999}));
    }
}