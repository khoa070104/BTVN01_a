/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package buoi2oop;

public class Buoi2OOP {
    // TẠO RA CLASS và TẠO RA OBJECT
    
    public static void main(String[] args) {
        // BUỔI NẤU ĂN TÌNH THƯƠNG
        // MÁI ÂM GIA ĐÌNH
        // BANH CHƯNG NGÀY TẾT
        
        
        
        KhungChuNhat banhChungA = new KhungChuNhat("Gao, Mo", "Day buoc, La");
        
        // Luyện Tập
        
        System.out.println(  banhChungA.getNguyenLieu() );
        
        banhChungA.setNguyenLieu( "Bot mi, dau phong"     );
         System.out.println(  banhChungA.getNguyenLieu());
        
        
    }
}
