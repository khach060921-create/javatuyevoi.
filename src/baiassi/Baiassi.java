/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baiassi;

import java.util.Scanner;

public class Baiassi {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        codeclass sp = new codeclass();
        codeclass sp1 = new codeclass("309","banh trung thu",100,10);
        codeclass app = new codeclass();
        codeclass app1 = new codeclass();
        codeclass app2 = new codeclass();
        int chon;
        do {
            System.out.println("Menu");
    System.out.println("1.Them san pham");
    System.out.println("2.Xem san pham");
    System.out.println("3.Cap nhat san pham");
    System.out.println("4.Tim san pham");
    System.out.println("5.Xoa san pham");
    System.out.println("6.Sap xep theo ten");
    System.out.println("0.Thoat");

            chon = sc.nextInt();

            switch (chon) {
                case 1:
                    sp.Nhap();
                    break;
                case 2:
                    sp.Xuat();
                    sp1.Xuat();
                    break;
                case 3:
                    sp.capNhat();
                    break;
                 case 4:
                app.timSanPham(sp, sp1);
                break;

                case 5:
                app.xoaSanPham(sp);
                break;

                case 6:
                app.sapXepTheoTen(sp, sp1);
                break;




                case 0:
                    System.out.println("Thoat chuong trinh");
                    break;
                default:
                    System.out.println("chon sai!");
            }
        } while (chon != 0);
    }
}
