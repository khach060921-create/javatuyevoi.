/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baiassi;

import java.util.Scanner;

/**
 *
 * @author NAM
 */
public class codeclass {
    public String maSP;
    public String tenSP;
    public double donGia;
    public int soLuong;

    public codeclass() {
    }

    public codeclass(String maSP, String tenSP, double donGia, int soLuong) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public String getMaSP() {
        return maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public double getDonGia() {
        return donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }
    

    public void Nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma SP: ");
        maSP = sc.nextLine();
        System.out.print("Nhap ten SP: ");
        tenSP = sc.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = sc.nextDouble();
        System.out.print("Nhap so luong: ");
        soLuong = sc.nextInt();
    }

    public void Xuat() {
        System.out.println("Ma SP: " + maSP);
        System.out.println("Ten SP: " + tenSP);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Thanh tien: " + thanhTien());
    }

    public double thanhTien() {
        return donGia * soLuong;
    }

    public void capNhat() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap don gia moi: ");
        donGia = sc.nextDouble();
        System.out.print("Nhap so luong moi: ");
        soLuong = sc.nextInt();
    }
   
public void timSanPham(codeclass sp, codeclass sp1) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Nhap ma SP can tim: ");
    String ma = sc.nextLine();

    if (sp.getMaSP() != null && sp.getMaSP().equalsIgnoreCase(ma)) {
        sp.Xuat();
    } else if (sp1.getMaSP() != null && sp1.getMaSP().equalsIgnoreCase(ma)) {
        sp1.Xuat();
    } else {
        System.out.println("Khong tim thay san pham");
    }
}
// CASE 5: Xoa san pham (don gian)
public void xoaSanPham(codeclass sp) {
    sp.setMaSP(null);
    sp.setTenSP(null);
    sp.setDonGia(0);
    sp.setSoLuong(0);
    System.out.println("Da xoa san pham");
}

public void sapXepTheoTen(codeclass sp, codeclass sp1) {
    if (sp.getTenSP() != null && sp1.getTenSP() != null) {
        if (sp.getTenSP().compareToIgnoreCase(sp1.getTenSP()) > 0) {
            codeclass temp = sp;
            sp = sp1;
            sp1 = temp;
        }
    }
    System.out.println("Da sap xep theo ten");
}

}

    




