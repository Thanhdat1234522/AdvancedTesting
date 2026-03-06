package com.example.sof3041final;
// 0 -17 chua thanh nien , 18-29 thanh nien , 30-60 truong thanh
public class TinhDoTuoi {
    public String tinhtuoi (int tuoi){
        if(tuoi >= 0 && tuoi <= 17){
            return "chua thanh nien";
        }else if(tuoi >= 18 && tuoi <= 29){
            return "thanh nien";
        }else if(tuoi >= 30 && tuoi <= 60){
            return "truong thanh";
        }else{
            return "khong hop le";
        }
    }
}
