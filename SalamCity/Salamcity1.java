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
        // int a=sc.nextInt();
        // int b=sc.nextInt();
        // System.out.println("Before Swapping a is "+a+" and b is "+b);
        // a=a+b;
        // b=a-b;
        // a=a-b;
        // System.out.println("After Swapping a is "+a+" and b is "+b);
//         Q5. Find the sum, difference, product, and quotient of two numbers.
        // int a=sc.nextInt();
        // int b=sc.nextInt();
        // System.out.println("the two no. of sum is "+(a+b)+" \nthe two numbers of diff is "+(a-b));
        // System.out.println("Answer: " + a * b+"\n the quotient of two no. "+a%b);
       // Q6. Check whether a number is odd or even.
        // if(a%2==0){
        //     System.out.println("the number is even no. "+a);
        // }
        // else{
        //     System.out.println("the no. is odd "+a);
        // }
        // int c=a%b;
       // Q7. Find the remainder of two numbers using the modulus (%) operator.

        // System.out.println("the two no. of reminder is "+a%b);
        System.out.println("Enter principat amount jo  maine diya ");
         double p=sc.nextDouble();
        System.out.println("Enter rate amount jo  maine bola 5% per year ");
         double r=sc.nextDouble();
        System.out.println("Enter time in years/month ");
         double t=sc.nextDouble();
         double si=(p*r*t)/100;
         double total=p+si;
        System.out.println("Simple Interest: " + si);
        System.out.println("Total Amount: " + total);







// Q8. Calculate simple interest using formula.




        sc.close();








    }
    
}
