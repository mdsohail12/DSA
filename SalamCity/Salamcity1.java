package SalamCity;

import java.util.Scanner;

import Dubai.firstoccurance;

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

        // Q8. Calculate simple interest using formula.
        // System.out.println("Enter principat amount jo  maine diya ");
        //  double p=sc.nextDouble();
        // System.out.println("Enter rate amount jo  maine bola 5% per year ");
        //  double r=sc.nextDouble();
        // System.out.println("Enter time in years/month ");
        //  double t=sc.nextDouble();
        //  double si=(p*r*t)/100;
        //  double total=p+si;
        // System.out.println("Simple Interest: " + si);
        // System.out.println("Total Amount: " + total);

             //         3. If-Else Statements
// Q9. Check whether a number is positive, negative, or zero.
// int n=sc.nextInt();
// if(n>0){
//     System.out.println("number is positive");
// }
// else if(n<0){
//     System.out.println("number is negative");
// }else System.out.println("number is 0");

// Q10. Find the largest among two numbers.
        // int a=sc.nextInt();
        // int b=sc.nextInt();
        // if(a>b){
        //     System.out.println("a is big");
        // }else if(b>a){
        //     System.out.println("b is big");
        // }
        // else System.out.println("both are equal");

// Q11. Find the largest among three numbers.
        // int a=sc.nextInt();
        // int b=sc.nextInt();
        // int c=sc.nextInt();
        // if(a>=b && a>=c){
        //     System.out.println("a is big");
        // }else if(b>=a && b>=c){
        //     System.out.println("b is big");
        // }else System.out.println("c is big");

// // Q12. Check if a person is eligible to vote.
// int person=sc.nextInt();
// if(person>=18){
//     System.out.println("the person eligible to vote");
// }else System.out.println("not eligible");

// Q13. Check whether a year is a leap year or not.
// int year= sc.nextInt();
// if(year%400==0 || (year % 4 == 0 && year % 100 != 0)){
//                 System.out.println("year is a leap year");
//             }else
//                 System.out.println("not a leap year");

// 4. Loops
// Q14. Print numbers from 1 to 10.
// int i=1;
// while (i<=10) {
//     System.out.println(i);
//     i++;
// }
// Q15. Print numbers from 10 to 1.
// int j=10;
// while (j>=1) {
//     System.out.println(j);
//     j--;
// }
// Q16. Find the sum of first N natural numbers.

// Q17. Print multiplication table of a number.
// int multiplication=sc.nextInt();
// int total=0;
// for (int i = 1; i <= 10; i++){
//     total=multiplication*i; 
//      System.out.println(multiplication+"*"+i+"="+total); 
// }

// Q18. Find factorial of a number.
// int n=sc.nextInt();
// int fact=1;
// while (n>00) {
//     fact=fact*n;
//     n--;
// }
// System.out.println(fact);
// Q19. Reverse a given number.
// int n=123;
// int rev=0;
//  while (n>0) {
//     int rem=n%10;
//     rev=rev*10+rem;
//     n=n/10;
//  }
//  System.out.println(rev);

// Q20. Count the number of digits in a number.
// int n=123;
// int count=0;
// while (n>0) {
//     int rem=n%10;
//   count++;
//     n=n/10;
// }
// System.out.println("the count of total no. is "+count);

// 5. Prime Numbers
// Q21. Check whether a number is prime or not.
// int num=sc.nextInt();
// int count=0;
// for(int i=1;i<=num;i++){
//         if(num%i==0){
//                 count++;
//                 System.out.println(i);
//         }
// }
// if(count==2){
//         System.out.println("number is prime");
// }else System.out.println("number is not prime");
// now we are using flag var we put flag=0 that means orime if flag=1 that means not prime
// int num1=13;
// int flag=0;
// for(int i=2;i<num1;i++){
//         if(num1%i==0){
//                 flag=1;
//                 break;
//         }
// }
//  if(flag==0){
//                 System.out.println("prime");
//         }else System.out.println("not prime");

// Q22. Print all prime numbers from 1 to 100.
// int n=sc.nextInt();
// for(int num = 2; num <= n; num++) {

//     int count = 0;

//     for(int i = 1; i <= num; i++) {

//         if(num % i == 0) {
//             count++;
//         }
//     }

//     if(count == 2) {
//         System.out.println(num);
//     }
// }
// int n=4;
// for(int i=0;i<n;i++){
//         for(int j=0;j<=i;j++){
//                 System.out.print("*");
//         }
//         System.out.println();
// }
// int n=4;
// for(int i=0;i<n;i++){
//         for(int j=n;j>=i;j--){
//                 System.out.print("*");
//         }
//         System.out.println();
// }

// int n1=4;
// for(int i=0;i<4;i++){
//         // for space
//         for(int j=0;j<i;j++){
//                 System.out.print(" ");
//         }
//         // print star
//         for(int j=n1;j>i;j--){
//                 System.out.print("*");
                
//         }

//         System.out.println();
// }

// int n=4;
// for(int i=0;i<n;i++){
//         // for space
//         for(int j=n-1;j>i;j--){
//                 System.out.print(" ");
//         }
//         // for star
//         for(int j=0;j<=i;j++){
//                 System.out.print("*");
//         }
//         System.out.println();

// }


// increasing order dimond star
// for(int i=0;i<=4;i++){
//         for(int j=0;j<i;j++){
//                 System.out.print("*");
//         }
//         System.out.println();
// }
// // decreasing order
// for(int i=3;i>=1;i--){
//         for(int j=0;j<i;j++){
//                 System.out.print("*");
//         }
//         System.out.println();
// }


// int n=4;
// for(int i=0;i<n;i++){
//         // for space
//         for(int j=0;j<i;j++){
//                 System.out.print(" ");
//         }
//         // for star printss
//         for(int j=0;j<=i;j++){
//                 System.out.print("*");
//         }
//         System.out.println();
// }

//  int rows = 4;
//   int cols = 5;

//         for(int i = 0; i < rows; i++) {

//             for(int j = 0; j < cols; j++) { 

//                 if(i == 0 || i == rows-1 || j == 0 || j == cols-1) {
//                     System.out.print("* ");
//                 }
//                 else {
//                     System.out.print("  ");
//                 }
//             }

//             System.out.println();
//         }


// int n = 4;

// for(int i = 1; i <= n; i++) {

//     // Left stars
//     for(int j = 1; j <= i; j++) {
//         System.out.print("* ");
//     }

//     // Middle spaces
//     for(int j = 1; j <= 2*(n-i); j++) {
//         System.out.print("  ");
//     }

//     // Right stars
//     for(int j = 1; j <= i; j++) {
//         System.out.print("* ");
//     }

//     System.out.println();
// }
// // Lower half
// for(int i = n; i >= 1; i--) {

//     // Left stars
//     for(int j = 1; j <= i; j++) {
//         System.out.print("* ");
//     }

//     // Middle spaces
//     for(int j = 1; j <= 2*(n-i); j++) {
//         System.out.print("  ");
//     }

//     // Right stars
//     for(int j = 1; j <= i; j++) {
//         System.out.print("* ");
//     }

//     System.out.println();
// }


// Print each character of a string one by one.
// String str="Sohail";
// for(int i=0;i<=str.length()-1;i++){
//     System.out.println(str.charAt(i));

// }
    
// Count vowels in a string.
// String str="sohail";
// int countVowel=0;
// for(int i=0;i<=str.length()-1;i++){
//     if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' || str.charAt(i)=='o'|| str.charAt(i)=='u'){
//         countVowel++;
//         System.out.println(str.charAt(i));

//     }

// }
//     System.out.println("the total vowe of this string "+countVowel);

// Reverse a string.
// String str="sohail";
// String rev="";
// // String original=str;
// for(int i=str.length()-1;i>=0;i--){
//     rev=rev+str.charAt(i);
// }
// System.out.println("Original: " + str);
// System.out.println("Reverse: " + rev);

//check palindrom number
// String str="madam";
// String rev="";
// // String original=str;
// for(int i=0;i<=str.length()-1;i++){
//     rev=rev+str.charAt(i);
// }
// if(str.equals(rev)){
//     System.out.println("The String is palindrome");
// }
// else {
//     System.out.println("Not palindrome");


// Q32. Convert a string to uppercase and lowercase.
// String str="madam";
// String str1="MADAM";
// System.out.println(str.toUpperCase());
// System.out.println(str1.toLowerCase());

//  Find the sum of first N natural numbers.
// int n=sc.nextInt();
// int sum=0;
// for(int i = 1; i <= n; i++){
//     // work
//     sum=sum+i;
//     System.out.println(sum);
// }
//     System.out.println(sum+" the total 1st n natural number is ");

// int n1 = 5;
// int sum = n1 * (n1 + 1) / 2;
// System.out.println(sum);
// Find factorial of a number.
// int n=sc.nextInt();
// int fact=1;
// while (n!=0) {
//        fact=fact*n;
//         n--;
// }
// System.out.println(fact);
// Q19. Reverse a given number.
// int n=123;
// int rev=0;
// while (n!=0) {
//        rev = rev * 10 + n % 10;
// //        System.out.print(rev);

//         n=n/10;
// }
// System.out.println(rev);


// Q20. Count the number of digits in a number.
// int n = 123;
// int count = 0;
// while (n != 0) {
//     count++;
//     n = n / 10;
// }
// System.out.println(count);

// Write a Java program to find the sum of all digits of a given number.
// int n=1234;
// int sum=0;
// while (n!=0) {
//         int rem=n%10;
//         sum=sum+rem;
//         n/=10;
// }
// System.out.println("sum of all no."+sum);

// Count how many even digits are present in a given number.
// int n= 123456;
// int count=0;
// while (n!=0) {
//         int rem=n%10;
//         if(rem%2==0){
//                 count++;
//         }
//         n/=10;
// }
// System.out.println("the total even no. is "+count);
// Output: 3

// Count the number of odd digits in a given number.
// int n= 1234567;
// int count=0;
// while (n!=0) {
//         int rem=n%10;
//         if(rem%2!=0){
//                 count++;
//         }
//         n/=10;
// }
// System.out.println("the total count of odd is "+count);
// Output: 4

// Write a Java program to find the largest digit and smallest in a given number.
// int n=58321;
// int min=Integer.MAX_VALUE;
// while (n!=0) {
//         int rem=n%10;
//         if(rem<min){
//                 min=rem;
//         }
//         n/=10;
// }
// System.out.println(min);
// Output: 8


// int n=58321;
// // int max=Integer.MAX_VALUE;
// int max=Integer.MIN_VALUE;
// while (n!=0) {
//         int rem=n%10;
//         if(rem>max){
//                 max=rem;
//         }
//         n/=10;
// }
// System.out.println(max);
// // Output: 8


// Count how many times a digit occurs
// Find how many times digit 3 occurs.
// int n= 1223334444;
// int count=0;
// while (n!=0) {
//         int rem=n%10;
//         if(rem==3){
//                 count++;
//         }
//         n/=10;
// } System.out.println("3 occurs total time is "+count);

// check palindrom
// int n=121;
// int original=n;
// int rev=0;
// while (n!=0) {
//         rev=rev*10+n%10;
//         n/=10;
// }
// if(original==rev){
//         System.out.println("the no. is palindrom"+original);
// }else System.out.println("not palindrome");

// Find the sum of even digits
// int n=123456;
// int sum=0;
// while (n!=0) {
//         int rem=n%10;
//         if(rem%2==0){
//                 sum=rem+sum;
//         }
//         n/=10;
// } System.out.println("sum of even no. is "+sum);
// Output: 12

// int n=1234567;
// int sum=0;
// while (n!=0) {
//         int rem=n%10;
//         if(rem%2!=0){
//                 sum=sum+rem;
//         }n/=10;
// }
// System.out.println("the total odd is "+sum);
// Count zeros in a number
// int n = 10203040;
// int count=0;
// while (n!=0) {
//         int rem=n%10;
//         if(rem==0){
//                 count++;
//         }
//         n/=10;
// }
// System.out.println("the total zeros is "+count);

// Expected output: 4

// Multiply all digits of a number
// int  n = 1234;
// int sum=1;
// while (n!=0) {
//         int rem=n%10;
//         sum=sum*rem;
//         n/=10;

// }
// System.out.println(sum);

// Next question: Find the first digit of a number
// int n = 150;
// int n = 58321;
// int lastDigit=0;
// while (n>=10) {
//         n=n/10;
// }
// System.out.println(n);

// Expected output: 5

// int n=1234;
// int tempt=0;
// while (n!=0) {
//         int rem=n%10;
//         tempt=rem;
//         n/=10;
// }
// System.out.println(tempt);

// int n=1234;
// int rem=n%10;
// System.out.println(rem);
// while (n>=10) {
        
// }

int n=23448;
int last =n%10;
 while (n>=10) {
        n=n/10;
 }
 int first=n;
 int sum=last-first;
 System.out.println(sum);

// int n=23448;
// int last =n%10;
//  while (n>=10) {
//         n=n/10;
//  }
//  int first=n;
//  int sum=first+last;
//  System.out.println(sum);












        sc.close();

    }
    
}
