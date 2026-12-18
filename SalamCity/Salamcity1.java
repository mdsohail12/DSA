package SalamCity;

import java.util.Scanner;

public class Salamcity1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to java space again");
        //         Q1. Store your name in a variable and print it.
        // String name=sc.nextLine();
        // System.out.println(name);
        // Q2. Store your age in a variable and print it.
        // int age=sc.nextInt();
        // System.out.println(age);
        // Q3. Add two numbers and print the result.
        // int a=sc.nextInt();
        // int b=sc.nextInt();
        // System.out.println(a+b);
        // Q4. Swap two numbers using a third variable.
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Before Swapping a is "+a+" and b is "+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After Swapping a is "+a+" and b is "+b);




        sc.close();








    }
    
}
