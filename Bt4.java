package org.example;
import java.util.Scanner;
public class Bt4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int n1 = sc.nextInt();
        System.out.print("Enter second number : ");
        int n2 = sc.nextInt();
        System.out.print("Enter operator: ");
        String op = sc.next();
        double kq;
        switch (op) {
            case "+":
                kq = n1 + n2;
                System.out.println(n1 + "+" + n2 + "=" + kq);
                break;
            case "-":
                kq = n1 - n2;
                System.out.println(n1 + "-" + n2 + "=" + kq);
                break;
            case "/":
                kq = 1.0*n1 / n2;
                System.out.println(n1 + "/" + n2 + "=" + kq);
                break;
            case "*":
                kq = n1*n2;
                System.out.println(n1 + "*" + n2 + "=" + kq);
                break;
            default :
                System.out.println("Nhap lai");
        }
    }
}
