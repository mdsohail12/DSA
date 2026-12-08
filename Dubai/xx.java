package Dubai;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class xx {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // System.out.println("HEllo now i am again start bro ");
        
        // System.out.println("Shal we Start bro ");
        // for(int i=0;i<n;i++){
        //     System.out.println("yes");

        // }

        // String str1="madam";
        // String str2="";
        // for(int i=str1.length()-1;i>=0;i--){
        //    str2=str2+str1.charAt(i);
        //     }

            //this if block wrong answer because here is two address compare not
            //actual content ok bro thats why getting wrong answer ok bro 
        // if(str1==str2){
        //     System.out.println(str1+"  is palindron");
        // }else{
        //     System.out.println(str1+" is not palindrome ok");
        // }


        //  if(str1.equalsIgnoreCase(str2)){
        //     System.out.println("Palindrome");
        // }else System.out.println("Not Palindrome");
        // System.out.println("now we will continue from this date ok bro ");


        // how to find the evenSum and OddSum bro ok /
        // int []arr={2, 5, 7, 8};
//         int n=sc.nextInt();
//         int []arr=new int[n];
//         for(int i=0;i<n;i++){
//               arr[i] = sc.nextInt();
//         }

//         int evenSum=0;
//         int oddSum=0;
//         for(int i=0;i < arr.length;i++){
//             if(arr[i]%2==0){
//                 System.out.println(arr[i]+" is an even no.");
//                 evenSum++;
//             }else{
//                 System.out.println(arr[i]+" is odd no.");
//                 oddSum++;
//             }

//         }
//       System.out.println("Total even is " + evenSum);
//       System.out.println("Total odd is " + oddSum);
            //  int a=sc.nextInt();
            //  int b=sc.nextInt();
            //  System.out.println("Before Swapping a="+a+" And b="+b);
            // //  start  the logic from here
            // a=a+b;
            // b=a-b;
            // a=a-b;
            // System.out.println("After Swapping a="+a+" And B="+b);

            // find the odd or even
            // int a=sc.nextInt();
            // if(a%2==0){
            //     System.out.println(a+" is even no.");
            // }else{
            //     System.out.println(a+" is odd no.");
            // }
            //  int a=sc.nextInt();
            //  int b=sc.nextInt();

            // int rem=a%b;
            // System.out.println(rem);
            // double p=sc.nextDouble();
            //  double r=sc.nextDouble();
            //  double t=sc.nextDouble();
            //  double si=p*r*t/100;
            //  System.out.println("simple interest is "+si);

            //  int a=sc.nextInt();
            //  if(a>0){
            //     System.out.println("this is positive alue");
            //  }else if(a<0){
            //     System.out.println("neagtive no.");
            //  }else{
            //     System.out.println("this no. ia zero");
            //  }

            //  int a=sc.nextInt();
            //  int b=sc.nextInt();
            // //  int c=sc.nextInt();
            //  if(a>b){
            //     System.out.println("a is big");
            //  }
            //  else{
            //     System.out.println("b is greater");
            //  }
            //   int a=sc.nextInt();
            //  int b=sc.nextInt();
            //  int c=sc.nextInt();
            //  if(a>b&&a>c){
            //     System.out.println("a big");
            //  }else if(b>a&&b>c){
            //     System.out.println("b is big");
            //  }else{
            //     System.out.println("c is big");
            //  }

            // int persong=sc.nextInt();
             
            //  if(persong>=18){
            //     System.out.println("lisgible to vote");
            //  }else{
            //     System.out.println("not eleigible");
            //  }
            // int year=sc.nextInt();
            // if(year%400==0 || (year % 4 == 0 && year % 100 != 0)){
            //     System.out.println(year+"year is a leap year");
            // }else{
            //     System.out.println("not a leap year");
            // }
            // int n=sc.nextInt();
            // int  i=1;
            // while(i<=n){
            //     System.out.println(i);
            //     // n--;
            //     i++; 
            // }

            // int n=sc.nextInt();
            // int sum=0;
            // while (n>=0) {
            //     sum+=n;
            //     n--;
            // }
            // System.out.println(sum);

            // int n=sc.nextInt();
            // int fact=1;
            // while (n>0) {
            //     fact=fact*n;
            //     n--;
            // }
            // System.out.println(fact);
            //  int n=sc.nextInt();//123=>321
            // while (n>0) {
            //     int rev=n%10;
            //     System.out.print(rev);
            //     n=n/10;
            // }

            // int n=sc.nextInt();
            // int digit=0;
            // while (n>0) {
            //     digit++;
            //     n/=10;
            // }
            // System.out.println(digit);
        //     int count=0;
        //        int a=sc.nextInt();
        //       for(int i=1;i<=a;i++){
        //         if(a%i==0){
        //             count++; 
        //         }
        //       }
        //        if(count==2) System.out.println("it is prime"); 
        // else System.out.println("not prime");

        // String name="sohail";
        // for(int i=0;i<name.length();i++){
        //     System.out.println(name.charAt(i));
        // }

        //  print string reverse
// SOHAIL-->LIAHOS;
// System.out.println("enter a string");
// String str=sc.next();
// for one by one letter print ok 
// for(int i=0;i<str.length();i++) 
// and reverse letter print now  we are running the loop reveerse order ok 
// for(int i=str.length()-1;i>=0;i--)
//     {
//     char ch=str.charAt(i);
//     System.out.println(ch);
// }

        // String wordCount="I love Java programming";
        // String wordCount="I   love    Java     programming";
        // // int count=1;
        // int count = 0;
        // for(int i=0;i<wordCount.length();i++){
            //this if can handle only one space but when come 
            //a lot of space this if cant handle bro ok so 
            //we have tu count always wor not space ok 
            //and when count word count always start from 0 ok 
    //          if (wordCount.charAt(i) != ' ' &&
    //     (i == 0 || wordCount.charAt(i - 1) == ' ')) {

    //     count++;
    // }

            // if(wordCount.charAt(i)==' ')
            //     {
            //     count++;
            // }
        // }
            // System.out.println("the total words in String is "+count);

        // String str1="madam";
        // String str2="";
        // for(int i=0;i<str1.length();i++){
        //     str2=str1.charAt(i)+str2;
        // }
        // if(str1.equalsIgnoreCase(str2)){
        //     System.out.println("palindrom");
        // }else{
        //     System.out.println("not palindrom");
        // }

        // Armstrong

        // int n=153;
        // int original=n;
        // int sum=0;
        // while(n!=0){
        //     int arm=n%10;
        //     arm=arm*arm*arm;
        //     sum+=arm;
        //     n=n/10;

        // }
        // if(sum==original){
        //     System.out.println("arm is "+sum);

        // }else{
        //     System.out.println("not arm");
        // }

        // int n=123;
        // int sum=0;
        // while(n!=0){
        //     int digit=n%10;
        //     sum+=digit;
        //     n=n/10;
        //         }System.out.println(sum);
//fibbonacci series ok 
        // int n=5;
        // int first=0;
        // int second=1;

        // for(int i=0;i<n;i++){
        //       System.out.print(first + " ");
        //      int next=first+second;
        //       first=second;
        //       second=next;
        // }

        // int n=75;
        // int sum=0;
        // while (n!=0) {
        //     int digit=n%10;
        //     sum+=digit;
        //     n/=10;
            
        // }System.out.println(sum);

        // int n = 1234;

        // int last = n % 10;//we storimg last digit 

        // while (n >= 10) {
        //     n = n / 10;
        // }

        // int first = n;//and here we are storing first digit ok 

        // int sum = first + last;

        // System.out.println("Sum of first and last digit = " + sum);

// int sum = 0;

// for(;; ) {
// int number=sc.nextInt();
//     sum+=number;
//     if(number==0) break;

//     // add number
// }System.out.println(sum);


// System.out.println("Enter a size of array ");
// int n=sc.nextInt();
// int []arr=new int [n];
// for (int i = 0;i < n; i++ ){
//     System.out.println("Enter a number");
//     arr[i]=sc.nextInt();
// }
// System.out.println(Arrays.toString(arr));
// int sum=0;
// for(int i=0;i<arr.length;i++){
//     sum+=arr[i];
// }
// System.out.println("Total number of Sum is "+sum);
// System.out.println("Total number of Avg is "+(float)sum/n);

                        // int []arr={10,20,30,40};
                        // int count=0;
                        // for(int i=0;i<arr.length;i++){
                        //     count++;
                        // }
                        // System.out.println("the total elemnt prent are "+count);

                        // int []arr={10,20,30,40,7};
                        // int counteven=0;
                        // int countodd=0;
                        // for(int i=0;i<arr.length;i++){
                        //     if(arr[i]%2==0){
                        //         counteven++;
                        //         System.out.println("only even is "+arr[i]);

                        //     }
                        //     else{
                        //         countodd++;
                        //         System.out.println("only odd"+arr[i]);
                        //     }
                        // }
                        // System.out.println("the total even no. is "+counteven);
                        // System.out.println("the total odd no is "+countodd);


                        // int []arr={10,20,30,40,7};
                        // // //for fint smallest
                        // int min=Integer.MAX_VALUE;
                        // for(int i=0;i<arr.length;i++){
                        //     if(arr[i]<min){
                        //         min=arr[i];
                        //     }
                        // }
                        // System.out.println("Smallest element present in the Array is "+min);

                        // //for find a largest 
                        // int max=Integer.MIN_VALUE;
                        // for(int i=0;i<arr.length;i++){
                        //     if(arr[i]>max){
                        //         max=arr[i];
                        //     }
                        // }
                        // System.out.println("Largest element present in the Array is "+max);

//                        int []arr={5, 9, 2, 7};
//                        int n=arr.length;
// int largest=Integer.MIN_VALUE;
// int secondLargest=Integer.MIN_VALUE;
// for(int i=0;i<n;i++){
//     int current=arr[i];
//     if(current>largest){
//         secondLargest=largest;
//         largest=current;
//     }
//     else if(current >secondLargest&&current!=largest){
//         secondLargest=current;
//     }
// }
// System.out.println("the largest no is "+largest);
// System.out.println("the second largest no .is "+secondLargest);
//                        int []arr={5, 9, 2, 7};
//                        int n=arr.length;
// int largest=Integer.MIN_VALUE;
// int secondLargest=Integer.MIN_VALUE;
// int thirdLargest=Integer.MIN_VALUE;
// for(int i=0;i<n;i++){
//     int current=arr[i];
//     if(current>largest){
//         thirdLargest=secondLargest;
//         secondLargest=largest;
//         largest=current;
//     }
//     else if(current >secondLargest&&current!=largest){
//         thirdLargest=secondLargest;
//         secondLargest=current;
//     }
// }
// System.out.println("the largest no is "+largest);
// System.out.println("the second largest no .is "+secondLargest);
// System.out.println("the third largest no .is "+thirdLargest);

// int []arr={1, 2, 3, 2, 4, 1};
// for(int i=0;i<arr.length;i++){
//     for(int j=i+1;j<arr.length;j++){
//         if(arr[i]==arr[j]){
//             System.out.println("duplicate no.at index"+i+"and "+arr[i]);
//         }
//     }
// }
// int []arr={1, 2, 3, 2, 4, 1};
// boolean isDuplicate = false;
// for(int i=0;i<arr.length;i++){
//      isDuplicate = false;
//     for(int j=i+1;j<arr.length;j++){
//         if(arr[i]==arr[j]){ 
//             isDuplicate = true;
//             break;
//         }
//     }
// }
// if(isDuplicate==true){
// System.out.println(Arrays.toString(arr));
// }
// else{
//    System.out.println("else chal rha h"+Arrays.toString(arr));

// }

//  int [] arr={1, 0, 3};
//        int n=arr.length;
//        int arraySum=0;
//        int total=n*(n+1)/2;

//        for(int x:arr){
//         arraySum+=x;
//        }
//        int missing=total-arraySum;
//        System.out.println("mising no is "+ missing);


// int []arr={50,40,30,20,10};
// for(int i =0;i<arr.length/2;i++){
//     int tempt=arr[i];
//     arr[i]=arr[arr.length-1-i];
//     arr[arr.length-1-i]=tempt;

// }
// System.out.println(Arrays.toString(arr));

// int[] arr = {10, 20, 30, 40, 50};

// boolean sorted = true;

// for(int i = 0; i < arr.length - 1; i++) {

//     if(arr[i] > arr[i + 1]) {
//         sorted = false;
//         break;
//     }
// }

// if(sorted) {
//     System.out.println("Array is sorted");
// } else {
//     System.out.println("Array is not sorted");
// }
// int []arr={1, 2, 3, 4};
//   int i=0;
//   int j=arr.length-1;
//   while (i<j) {
//     int temp=arr[i];
//             arr[i]=arr[j];
//             arr[j]=temp;
//     i++;
//     j--;
//   }
//          System.out.println(Arrays.toString(arr));

//  int i=0;
//  int n=10;
//  while (i<=n) {
//     System.out.println("i love you java");
//     i++;
//  }

// int []arr={1,0,3};
// int n=arr.length;
// int sum=0;
// int total=n*(n+1)/2;
// for(int x:arr){
//     sum+=x;
// }
// int missing=total-sum;
// System.out.println("the mising no. is "+missing);


// moved all zero to end ok 
// int []arr={0,1,0,3,12};
// int index=0;
// int n=arr.length;
// System.out.println(n);
// for(int i=0;i<n;i++){
//     if(arr[i]==0){
//         continue;
//     }else{
//          arr[index]=arr[i];
//          index++;

//     }
// }
//   while (index < arr.length) {
//             arr[index] = 0;
//             index++;
//         }
// System.out.println(Arrays.toString(arr));

// System.out.println("Now bro all clear code ok with logical");

// moved all zero to begginging ok 
// int []arr={0,1,0,3,12};
// int index=0;
// int n=arr.length;
// System.out.println(n);//5
// for(int i =0;i<n;i++){
//    if (arr[i] == 0) {

//                 int temp = arr[index];
//                 arr[index] = arr[i];
//                 arr[i] = temp;

//                 index++;
//             }

// }
// System.out.println(Arrays.toString(arr));



// System.out.println("NOw i am going to do coding bro ok");

// int []arr={10, 20, 30, 40, 50, 60, 70};
// int []arr={5, 12, 18, 25, 31, 44, 57, 63, 79};
// int target=44;
// // int target=60;
// int left=0;
// int right=arr.length-1;
// while (left<=right) {
//     int mid=(left+right)/2;
//    if(arr[mid] == target){
//     System.out.println(arr[mid] + " found at index " + mid);
//     break;
// }
//     else if(arr[mid]<target){
//           left=mid+1;

//     }else{
//         right=mid-1;
//     }
  
    
// }

// int i=0;
// while (i<=10) {
//     System.out.println("Allah hu akbar");
//     System.out.println("change my mind");
//     i++;
// }
// int i=0;
// while (i<=10) {
//     System.out.println("sohail");
//     i++;
// }

// System.out.println("we have started to codeing now again ok ");
                    //   int []arr={0,1,0,3,12};
                    //   int index=0;
                    //   int n=arr.length;
                    //   for(int i=0;i<n;i++){
                    //     if(arr[i]==0){
                    //         continue;
                    //     }else{
                    //         arr[index]=arr[i];
                    //         index++;
                    //     }
                    //   }
                    //   while (index<n) {
                    //     arr[index]=0;
                    //     index++;
                    //   }
                    //   System.out.println(Arrays.toString(arr));
                    //   System.out.println("start all 0 moved first");

                    //   int []arr={0,1,0,3,12};
                    //   int n1=arr.length;
                    //   int index=0;
                    //   for(int i=0;i<n1;i++){
                    //     if(arr[i]==0){
                    //         // swap the no.
                    //         int tempt=arr[index];
                    //         arr[index]=arr[i];
                    //         arr[i]=tempt;
                    //         index++;
                    //     }
                    //     System.out.println(Arrays.toString(arr));
                    //   }
                //     int []arr={10,20,30,40,50};
                //     int n=arr.length;
                //     int original=arr[0];
                //     for(int i=1;i<n;i++){
                //         arr[i-1]=arr[i];
                //     }
                //    arr[n-1]=original;
                //     System.out.println(Arrays.toString(arr));
                //     System.out.println("i have change my mind");

                    // int []arr={10,20,30,40,50};
                    // int n=arr.length;
                    // int original=arr[n-1];
                    // for(int i=arr.length-1;i>0;i--){
                    //     arr[i]=arr[i-1];
                    // }
                    // arr[0]=original;
                    // System.out.println(Arrays.toString(arr));
                    // int i=0;
                    // while(i<=10){
                    //     System.out.println("changed");
                    //     i++;
                    // }

                    // int num=75;
                    // int sum=0;
                    // while(num!=0){
                    //     int rem=num%10;
                    //     sum=sum+rem;
                    //     num=num/10;
                    // }
                    // System.out.println(sum);

                    // for(int i=0;i<4;i++){
                    //     for(int j=0;j<=i;j++){
                    //         System.out.print("*");
                    //     }
                    // System.out.println(" ");
                    // }
                    // System.out.println(" ");

                    // for(int i=0;i<4;i++){
                    //     for(int j=4;j>i;j--){
                    //         System.out.print("*");
                    //     }
                    //     System.out.println("");
                    // }
                    int i=0;

                    while (i>=50) {
                        System.out.println("we are trying to start my coding but stucking ");
                        i++;
                        
                    }

                    





                        




        
       

      

        



           





        sc.close();

    }
    
}
