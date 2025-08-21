package org.example;
import java.util.Scanner;
public class Bt6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter gpa: ");
        double gpa = sc.nextDouble();
        if (gpa >= 9.0 && gpa <= 10){
            System.out.println("Excellent");
        }
        else if(gpa >= 8.0){
            System.out.println("Good");
        }
        else if (gpa >= 6.5){
            System.out.println("Fair");
        }
        else if (gpa >= 5.0){
            System.out.println("Average");
        }
        else {
            System.out.println("Fail");
        }

    }
}
