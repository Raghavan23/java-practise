class methodPractise
{

    //Calling methods using static

    // static int max(int x,int y)
    // {
    //     if (x > y) {
    //         return x;
    //     } else {
    //         return y;
    //     }
    // }
    // public static void main(String[] args) {
    //     int a=10,b=15;
    //     System.out.println(max(a, b));
    // }

    //Calling methods using Object declaration

    // int max(int x,int y)
    // {
    //     if (x >y) {
    //         return x;
    //     } else {
    //         return y;
    //     }
    // }

    // public static void main(String[] args) {
    //     int a=11,b=17;
    //     methodPractise mp = new methodPractise();
    //     System.out.println(mp.max(a, b));
    // }


    //Passing objects as an reference

    // static void update(int A[])
    // {
    //     A[0] = 8;
    //     for (int i = 0; i < A.length; i++) {
    //         System.out.print(A[i]+",");
    //     }
    //     System.out.println("");
    // }

    // public static void main(String[] args) {
    //     int A[] = {4,11,17,23};

    //     for (int i = 0; i < A.length; i++) {
    //         System.out.print(A[i]+",");
    //     }
    //     System.out.println("");

    //     update(A);

    //     for (int i = 0; i < A.length; i++) {
    //         System.out.print(A[i]+",");
    //     }
    //     System.out.println("");
    // }

    //finding prime number
    // static boolean isPrime(int n){
    //     for (int i = 2; i <= (n/2); i++) {
    //         if (n % i == 0) {
    //             return false;
    //         }
    //     }
    //     return true;
    // }

    // public static void main(String[] args) {
    //     int n = 22;
    //     boolean result = isPrime(n);
    //     System.out.println(result);
    // }

    //finding gcd

    // static int gcd(int m,int n){
    //     while (m != n) {
    //         if(m > n) m = (m - n);  
    //         else n = (n - m);
    //     }
    //     return m;
    // }
    // public static void main(String[] args) {
    //     System.out.println(gcd(35, 56));
    // }

    //Max element in an array

    // static int max(int A[]){
    //     int max = A[0];
    //     for (int i = 0; i < A.length; i++) {
    //         if(max < A[i]) max = A[i];
    //     }
    //     return max;
    // }

    // public static void main(String[] args) {
    //     int A[] = {8,11,17,23};
    //     System.out.println(max(A));
    // }

    //Method overloading

    //finding the area of rectangle and circle

    // static int area(int x, int y){
    //     return x * y;
    // }

    // static double area(double r){
    //     return (Math.PI * r * r);
    // }

    // public static void main(String[] args) {
    //     System.out.println(area(10, 5));
    //     System.out.println(area(2.5));
    // }

    //overload method to reverse an integer - 237

    // static int reverse(int n){
    //     int reverse=0,remainder;
    //     while (n!=0) {
    //         remainder = n % 10;
    //         reverse = reverse * 10 + remainder;
    //         n = n/10;
    //     }
    //     return reverse;
    // }

    // static void reverse(int A[]){
    //     int [] B = new int[A.length];
    //     for (int i = A.length-1,j=0; i>=0;i--,j++) {
    //         B[j] = A[i];
    //         System.out.print(B[j]+",");
    //     }
    //     System.out.println("");
    // }

    // public static void main(String[] args) {
    //     System.out.println(reverse(237));
    //     int A[] = {1,2,3,4,5};
    //     reverse(A);
    // }

    // static void userName(String email){
    //     int a = email.indexOf('@');
    //     String name = email.substring(0,a);
    //     System.out.println(name);
    // }
    // public static void main(String[] args) {
    //     String email = "vijay@gmail.com";
    //     userName(email);
    // }
}