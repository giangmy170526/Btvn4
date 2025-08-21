package org.example;
import java.util.Scanner;
public class Bt7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Nhap so 1: ");
        int n1 = sc.nextInt();
        System.out.print("Nhap so 2: ");
        int n2 = sc.nextInt();
        System.out.print("Nhap so 3: ");
        int n3 = sc.nextInt();
        int max ;
        if (n1 > n2){
            max = n1;
        }
        else max = n2;
        if (n3 > max){
            max = n3;
        }
        System.out.println("The largest number is " + max);
    }
}
