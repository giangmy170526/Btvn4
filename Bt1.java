package org.example;
import java.util.Scanner;
public class Bt1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so nguyen: ");
        int n = sc.nextInt();
        if (n % 2 == 0) System.out.println(n + " is even number");
        else System.out.println(n + "is odd number");
    }
}
