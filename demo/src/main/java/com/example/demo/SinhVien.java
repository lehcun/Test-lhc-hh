package com.example.demo;

public class SinhVien {
    private int id;
    private String ten;
    private int tuoi;
    private String nganh;

    //Constructor rỗng - Jackson cần cái này để hoạt động
    public SinhVien() {
    }

    public SinhVien(int id, String ten, int tuoi, String nganh) {
        this.id = id;
        this.ten = ten;
        this.tuoi = tuoi;
        this.nganh = nganh;
    }

    // Getter và Setter cho từng thuộc tính
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getTen() {
        return ten;
    }
    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getTuoi() {
        return tuoi;
    }
    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public String getNganh() {
        return nganh;
    }
    public void setNganh(String nganh) {
        this.nganh = nganh;
    }
}
