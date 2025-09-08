/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package student;

/**
 *
 * @author NCPC
 */
public class Student {
    public int mssv, yearOfBirth;
    public String name, major;

    public Student(int mssv, int yearOfBirth, String name, String major) {
        this.mssv = mssv;
        this.yearOfBirth = yearOfBirth;
        this.name = name;
        this.major = major;
    }

    public int getMssv() {
        return mssv;
    }

    public void setMssv(int mssv) {
        this.mssv = mssv;
    }

    public int getYearOfBirth() {
        return yearOfBirth;
    }

    public void setYearOfBirth(int yearOfBirth) {
        this.yearOfBirth = yearOfBirth;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    @Override
    public String toString() {
        return "Student{" + "mssv=" + mssv + ", yearOfBirth=" + yearOfBirth + ", name=" + name + ", major=" + major + '}';
    }
    
    
    
}
