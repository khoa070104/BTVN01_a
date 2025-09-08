/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package student;

/**
 *
 * @author NCPC
 */
public class Main {
    
    // Tôi muốn lưu trữ thông tin của nhiều sinh viên, vui lòng giúp tôi với
    public static void main(String[] args) {
        
        // Sinh viên: MSSV, Name, Major, DOB
        
        // Giải pháp: Tạo 1 cái khung Student có 4 tt MSSV, Name, Major, DOB
        // Mỗi lần mún lưu 1 hsinh, chỉ việc tạo 1 object từ khung đó
        
        Student stdA = new Student(123, 2008, "Nguyen Van A", "SE");
        Student stdB = new Student(124, 2009, "Nguyen Van C", "AI");
        
        System.out.println(stdB.toString());
        
    }
            
}
