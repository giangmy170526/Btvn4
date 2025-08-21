package org.example;

import java.util.Scanner;

public class Bt10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int c1 = sc.nextInt() , c2 = sc.nextInt() , c3 = sc.nextInt();
        if (c1 + c2 > c3 && c1 + c3 > c2 && c2 + c3 > c1){
            if (c1 == c2 && c2 == c3){
                System.out.println("Tam giac deu");
            }
            else if (c1 == c2 || c1 == c2 || c2 == c3){
                System.out.println("Tam giac can");
            }
            else if (c1*c1 + c2*c2 == c3*c3 || c3*c3 + c2*c2 == c1*c1 || c1*c1 + c3*c3 == c2*c2){
                System.out.println("Tam giac vuong");
            }
            else System.out.println("Tam giac binh thuong");
        }
        else {
            System.out.println("Khong phai tam giac");
        }
    }

}
