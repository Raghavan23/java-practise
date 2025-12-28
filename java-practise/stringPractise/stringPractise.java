import java.util.Scanner;

class stringPractise
{
    // public static void main(String[] args) {
    //     String str1 = "Raghavan";
    //     String str2 = new String("    Raghavan   ");
    //     System.out.println(str1.compareTo(str2.trim()));
    // }

    //conditional statement practise
    // public static void main(String[] args) {
    //     String str;
    //     System.out.println("Enter the String: ");
    //     Scanner sc = new Scanner(System.in);
    //     str = sc.nextLine();

    //     if(str.matches("[01]+")){
    //         System.out.println("Binary Radix = 2 ");
    //     }

    //     else if(str.matches("[0-7]+")){
    //         System.out.println("Octal Radix = 8 ");
    //     }

    //     else if(str.matches("[0-9]+")){
    //         System.out.println("Decimal Radix = 10 ");
    //     }

    //     else if(str.matches("[0-9A-F]+")){
    //         System.out.println("HexaDecimal Radix = 16 ");
    //     }
    // }

    // public static void main(String[] args) {
    //     int year = 2020;

    //     if(year % 4 == 0){
    //         if (year % 100 == 0) {
    //             if (year % 400 == 0) {
    //                 System.out.println("Its a leap year");
    //             } else { 
    //                 System.out.println("Its not a leap year");
    //             }
    //         } else {
    //             System.out.println("Its a leap year");
    //         }
    //     } else {
    //         System.out.println("Its not a leap year");
    //     }
        
    // }

//     public static void main(String[] args) {
//         String link = "http//:www.google.com";

//         if (link.startsWith("https") && link.endsWith(".com")) {
//             System.out.println("It is Hyper-Text Transfer protocal also its a commerical website");
//         }

//         else if (link.startsWith("ftp") && link.endsWith(".com")) {
//             System.out.println("It is File Transfer protocal also its a commerical website");
//         }

//         else if (link.startsWith("https") && link.endsWith(".net")) {
//             System.out.println("It is Hyper-Text Transfer protocal also its a network website");
//         }

//         else if (link.startsWith("ftp") && link.endsWith(".net")) {
//             System.out.println("It is File Transfer protocal also its a network website");
//         }

//         else{
//             System.out.println("The provided link is incorrect, please try again :(");
//         }
//     }

    //switch case practise
    // public static void main(String[] args) {
    //     int number;
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("Enter a number: ");
    //     number = sc.nextInt();

    //     switch (number) {
    //         case 1:
    //             System.out.println("Monday");
    //             break;
    //         case 2:
    //             System.out.println("Tuesday");
    //             break;
    //         case 3:
    //             System.out.println("Wednesday");
    //             break;
    //         case 4:
    //             System.out.println("Thursday");
    //             break;
    //         case 5:
    //             System.out.println("Friday");
    //             break;
    //         case 6:
    //             System.out.println("Saturday");
    //             break;
    //         case 7:
    //             System.out.println("Sunday");
    //             break;
    //         default:
    //             System.out.println("Invalid Number");
    //             break;
    //     }
    // }

    // public static void main(String[] args) {
    //     String url;
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("enter a string url: ");
    //     url = sc.nextLine();
    //     int lastDotIndex = url.lastIndexOf("."); 
    //     String urlDomain = url.substring(lastDotIndex+1);
        
    //     switch (urlDomain) {
    //         case "com":
    //             System.out.println("Its a commercial website");
    //             break;
    //         case "gov":
    //             System.out.println("Its a governmental website");
    //             break;
    //         case "net":
    //             System.out.println("Its a network website");
    //             break;
    //         default:
    //             System.out.println("The given URL is invalid");
    //             break;
    //     }

    // }

    //Make a Menu driven program for calculator

    // public static void main(String[] args) {
        
    //     int result,a,b;
    //     Scanner sc = new Scanner(System.in);
    //     String operation;
    //     System.out.println("Enter an operation to be performed: ");
    //     operation = sc.nextLine();
    //     System.out.println("Enter the operands a & b: ");
    //     a = sc.nextInt();
    //     b = sc.nextInt();

    //     switch (operation) {
    //         case "add":
    //             result = a + b;
    //             System.out.println("result = "+result);
    //             break;
    //         case "sub":
    //             result = a - b;
    //             System.out.println("result = "+result);
    //             break;
    //         case "mul":
    //             result = a * b;
    //             System.out.println("result = "+result);
    //             break;
    //         case "div":
    //             result = a / b;
    //             System.out.println("result = "+result);
    //             break;
        
    //         default:
    //             System.out.println("Invalid operation or invalid number.");
    //             break;
    //     }
    // }

    //Basic string problems
    //1. Reversing a string

    // public static void main(String[] args) {
    //     StringBuilder str1 = new StringBuilder("hello");
    //     System.out.println(str1.reverse());
    // }

    //2.count vowels and consanants

    // public static void main(String[] args) {
    //     String str2 = "java";
    //     if (str2) {
            
    //     }
    // }
}