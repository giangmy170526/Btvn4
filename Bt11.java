package org.example;

import java.util.Scanner;

public class Bt11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt() , b = sc.nextInt() , c = sc.nextInt();
        long denta = (long) b*b - 4*a*c ;
        if (a == 0){
            System.out.println("x = " + 1.0*(-c)/b);
        }
        else {
            if (denta > 0){
                double x1 = (-b + Math.sqrt(denta))/2*a ;
                double x2 = (-b - Math.sqrt(denta))/2*a ;
                System.out.println("x1 = " + x1);
                System.out.println("x2 = " + x2);
            }
            else if (denta == 0){
                System.out.println("x1 = x2 = " + 1.0*(-b/2*a));
            }
            else {
                System.out.println("Vo nghiem");
            }
        }
    }
}
