package org.example;

import java.util.Scanner;

public class Bt2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the age: ");
        int age = sc.nextInt();
        if (age >= 0 && age <= 12){
            System.out.println("Child");
        }
        else if (age <= 19){
            System.out.println("Teenager");
        }
        else if(age <= 59){
            System.out.println("Adult");
        }
        else {
            System.out.println("Senior");
        }
    }
}
