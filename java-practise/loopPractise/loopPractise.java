import java.util.Scanner;

class loopPractise
{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Display Multiplication table
        
        // for(int i=1; i<10;i++){
        //     int result = 5 * i;
        //     System.out.println("5 * "+ i +" = "+ result);
        // }

        //Find sum of n numbers

        // int n = 10,i=0,sum=0;
        // while(i<=n){
        //     sum += i;
        //     i++;
        // }
        // System.out.println(sum);

        // int n = 10, sum = 0;
        // for(int i=0; i<= n; i++){
        //     sum += i;
        // }
        // System.out.println(sum);

        //to print factorial of a number

        // int fact=1,i;

        // for(i = 1; i<=5; i++){
        //     fact *= i;
        // }
        // System.out.println(fact);

        // int factorial=1,j=1;

        // while(j<=5){
        //     factorial *= j;
        //     j++;
        // }
        // System.out.println(factorial);

        //Display digits of a number

        // System.out.println("Enter a number: ");
        // int n = sc.nextInt();

        // while(n > 0){
        //     int r = n % 10;
        //     n = n/10;
        //     System.out.println(r);
        // } 

        //Display digits in straight order
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int temp = n;
        int divisor = 1;
        while (temp>10) {
            divisor *= 10;
            temp /= 10;
        }
        System.out.println("Display digits in straight order");
        while (divisor>0) {
            int digit = n/divisor;
            System.out.println(digit);
            n %= divisor;
            divisor /= 10;
        }
        
        //Count Digits of a number
        // System.out.println("Enter a number to be counted: ");
        // int n = sc.nextInt();
        // int count=0;

        // while(n>0){
        //     n = n / 10;
        //     count++;
        // }
        // System.out.println(count);

        //to check whether a given number is armstrong or not

        // System.out.println("Enter a number to be checked: ");
        // int num = sc.nextInt();
        // int originalNum = num;
        // int sum = 0;

        // while(num>0){
        //     int r = num % 10;
        //     num = num / 10;
        //     sum = sum + (r * r * r);
        // }
        // if (sum == originalNum) {
        //     System.out.println("The given number is armstrong");
        // } else {
        //     System.out.println("The given number is not armstrong");
        // }

        //reversing a number

        // System.out.println("Enter a number to be reversed: ");
        // int num = sc.nextInt();
        // int reverse = 0;

        // while(num>0){
        //     int remainder = num % 10;
        //     reverse = reverse * 10 + remainder;
        //     num = num/10;
        // }
        // System.out.println(reverse);

        //to check a number is palindrome
        // System.out.println("Enter a number to check: ");
        // int num = sc.nextInt();
        // int originalNum = num;
        // int reverse = 0; //131

        // while(num>0){
        //     int remainder = num % 10;
        //     reverse = reverse * 10 + remainder;
        //     num = num / 10;
        // }
        // if (reverse == originalNum) {
        //     System.out.println("its a palindrome");
        // } else {
        //     System.out.println("its not a palindrome");
        // }

        //Display number in words

        // System.out.println("Enter the numbers to be displayed in words: ");

        // int num = sc.nextInt();
        // String str = "";

        // while(num>0){
        //     int r = num % 10;
        //     num = num/10;
        //     str = str + r;
        // }

        // char c;
        // for(int i = str.length()-1;i>=0;i--){

        //     c = str.charAt(i);

        //     switch (c) {
        //         case '0':
        //             System.out.print("Zero ");
        //             break;
        //         case '1':
        //             System.out.print("One ");
        //             break;
        //         case '2':
        //             System.out.print("Two ");
        //             break;
        //         case '3':
        //             System.out.print("Three ");
        //             break;
        //         case '4':
        //             System.out.print("Four ");
        //             break;
        //         case '5':
        //             System.out.print("Five ");
        //             break;
        //         case '6':
        //             System.out.print("Six ");
        //             break;
        //         case '7':
        //             System.out.print("Seven ");
        //             break;
        //         case '8':
        //             System.out.print("Eight ");
        //             break;
        //         case '9':
        //             System.out.print("Nine ");
        //             break;
            
        //         default:
        //             System.out.println("Invalid Number");
        //             break;
        //     }
        // }

        //Arithmetic Progression Series

        // System.out.println("Enter the number of terms: ");
        // int n = sc.nextInt();
        // System.out.println("Enter the starting term: ");
        // int a = sc.nextInt();
        // System.out.println("Enter the common difference: ");
        // int d = sc.nextInt();

        // int result = a;
        // System.out.println("The Arithmetic Series is: ");
        // for(int i=0 ; i<n ; i++){
        //     System.out.print(result+",");
        //     result = result + d;
        // }

        //Display Geomteric Progression

        // System.out.println("Enter the number of terms: ");
        // int n = sc.nextInt();
        // System.out.println("Enter the starting term: ");
        // int a = sc.nextInt();
        // System.out.println("Enter the common difference: ");
        // int r = sc.nextInt();

        // int result = a;

        // System.out.println("The Geometric Series is:");
        // for(int i = 0; i<n ; i++){
        //     System.out.print(result+",");
        //     result = result * r;
        // }

        //Displaying Fibonacci series

        // int startingNum =0,nextNum = 1;
        // int n = 10;
        // int Fibonacci;
        // for(int i=0;i<n;i++){
        //     if (i==0) {
        //         System.out.println(0);
        //     }
        //     else if(i==1){
        //         System.out.println(1);
        //     } else {
        //     Fibonacci = startingNum + nextNum;
        //     startingNum = nextNum;
        //     nextNum = Fibonacci;
        //     System.out.println(Fibonacci);
        //     }
        // }

        //Nested Loops - Printing Patterns

        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=5;j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println("");
        // }

        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=5;j++){
        //         System.out.print(i+" ");
        //     }
        //     System.out.println("");
        // }

        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=5;j++){
        //         System.out.print(i+j+" ");
        //     }
        //     System.out.println("");
        // }

        // int count = 0;
        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=5;j++){
        //         count++;
        //         System.out.format("%02d ",count);
        //     }
        //     System.out.println("");
        // }

        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println("");
        // }

        // int count = 0;
        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=i;j++){
        //         count++;
        //         System.out.print(count+" ");
        //     }
        //     System.out.println("");
        // }

        // for(int i=1;i<=5;i++){
        //     for(int j=5;j>=i;j--){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println("");
        // }

        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=5-i+1 ;j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println("");
        // }

        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=5;j++){
        //         if(i<=j){
        //             System.out.print("* ");
        //         } else {
        //             System.out.print(" ");    
        //         }
        //     }
        //     System.out.println("");
        // }
    }
}