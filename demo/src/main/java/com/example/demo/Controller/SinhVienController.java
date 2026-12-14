package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.SinhVien;

@RestController // đánh dấu class này là controller REST
@RequestMapping("/api/sinhvien") // tiền tố URL chung cho MỌI endpoint trong class này
public class SinhVienController {
    // Dữ liệu tạm thời trong bộ nhớ (in-memory) chưa cần database
    private final List<SinhVien> danhSach = new ArrayList<>(List.of(
            new SinhVien(1, "Nguyen Van A", 20, "CNTT"),
            new SinhVien(2, "Tran Thi B", 21, "Kinh Te"),
            new SinhVien(3, "Le Van C", 22, "Dien Tu")));

    @GetMapping // GET /api/sinhvien
    public List<SinhVien> laySinhVien() {
        return danhSach;
    }

    @GetMapping("/{id}") // GET /api/sinhvien/{id} => id = 2
    public SinhVien layTheoId(@PathVariable int id) { // @PathVariable để lấy giá trị từ URL path
        for (SinhVien sv : danhSach) {
            if (sv.getId() == id) {
                return sv; // tìm thấy => trả về object đó
            }
        }
        return null; // không tìm thấy => trả về null
    }
}
