/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buoi2oop;

/**
 *
 * @author NCPC
 */
public class KhungChuNhat { // Ba ơi ba, ba cho nguyên Lieeu đi ba
                            // Ba ơi ba , ba cho vật liệu vào đi ba
    // B1: Thuộc tích cho Class
    public String nguyenLieu; 
    public String vatLieu;

    // Ví dụ: Anh mún tạo 1 cái bánh chưng
    // Anh sẽ cần nguyên liệu là Nếp, mỡ
    //            vật liệu : lá và dây buộc
    // B2: Phễu 
    public KhungChuNhat(String nguyenLieu, String vatLieu) { // Tức là phễu đang ko có nhu cầu nhận giá tr
        this.nguyenLieu = nguyenLieu;
        this.vatLieu = vatLieu;
    }
  
    // B3: Hàm hành động: Getter /Setter

    // Má ư má, get money má , get money cho con,  400k  má, mua khóa học PRO192 Plus 

    // Set Avatar , Set Love

    public String getNguyenLieu() {
        return nguyenLieu;
    }

    public void setNguyenLieu(String nguyenLieu) {
        this.nguyenLieu = nguyenLieu;
    }

    public String getVatLieu() {
        return vatLieu;
    }

    public void setVatLieu(String vatLieu) {
        this.vatLieu = vatLieu;
    }

}
