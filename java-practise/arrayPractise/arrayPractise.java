import java.util.*;

class arrayPractise
{
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int a[] = new int[5];

        // System.out.println("Enter any 5 array elements: ");
        // for(int i=0; i<a.length; i++){
        //     a[i] = sc.nextInt();
        // }

        // System.out.println("The array elements are: ");
        // for(int i=0; i<a.length;i++){
        //     System.out.println(a[i]);
        // }

        // System.out.println("FOR-EACH-LOOP :");
        // for (int x : a) {
        //     System.out.println(x);
        // }

        //To find sum of all elements in an array

        // int A[] = {1,2,3,4};
        // int sum=0;
        // for (int x : A) {
        //     sum += x;
        //     System.out.println(sum);
        // }

        //Searching an element

        // int A[] = {1,2,3,4,5,6,7,8,9};
        // int key = 6;
        // for(int i=0;i<A.length;i++){
        //     if (A[i] == key) {
        //         System.out.println("The element is found at position-"+A[i]);
        //         System.exit(0);
        //     } 
        // }
        // System.out.println("The element is not found!");

        //To find maximum in an array

        // int A[] = {2,4,1,6,8,11,8,17,23,9};
        // int max = A[0];

        // for(int i=0; i<A.length; i++){
        //     if (A[i]>max) {
        //         max = A[i];
        //     }
        // }
        // System.out.println("Maximum element in the array:"+max);

        //To find Second Largest element

        // int A[] = {5,6,12,8,11,17,23};
        // int max1,max2;
        // max1 = max2 = A[0];

        // for(int i=0; i<A.length; i++){
        //     if (A[i] > max1) {
        //         max2 = max1;
        //         max1 = A[i];
        //     } else if(A[i] > max2){
        //         max2 = A[i];
        //     }
        // }
        // System.out.println("The Second Largest element is "+max2);

        //Rotating an array - left rotation

        // int A[] = {12,4,5,3,11,9,15,7};

        // for(int x : A){
        //     System.out.print(x+",");
        // }
        // System.out.println("");

        // int temp = A[0];

        // for(int i=1;i<A.length;i++){
        //     A[i-1] = A[i];
        // }
        // A[A.length-1] =temp;

        // for(int x : A){
        //     System.out.print(x+",");
        // }
        // System.out.println("");

    //Rotating an array in right

    // int A[] = {12,4,5,3,11,9,15,7};
    // int temp = A[A.length -1];

    // for (int x : A) {
    //     System.out.print(x+",");
    // }
    // System.out.println("");
    
    // for(int i=A.length-1;i>0;i--){
    //     A[i] = A[i-1];
    // }
    // A[0] = temp;

    // for (int x : A) {
    //     System.out.print(x+",");
    // }
    // System.out.println("");


    //Deleting an element

    // int A[] = new int[10];
    // A[0] = 5;
    // A[1] = 9;
    // A[2] = 6;
    // A[3] = 10;
    // A[4] = 12;
    // A[5] = 7;

    // int size = 6;
    // int index = 1;

    // if (index<0 || index>size) {

    //     System.out.println("Invalid index for deletion");

    // } else {

    //     int elementToBeDeleted = A[index];

    //     for(int i=index;i<size-1;i++){
    //         A[i] = A[i+1];
    //     }

    //     A[size-1] = 0; // to delete the last element which is still displayed in array

    //     size--; // to reduce the logical size of the array
        
    //     System.out.println("The deleted element is: "+elementToBeDeleted);
    //     System.out.println("Array After deletion: ");
    //     for (int i=0; i<size;i++) {
    //         System.out.print(A[i]+",");
    //     }
    //     System.out.println("");
    // }


    //Inserting an element in an array

    // int A[] = new int[10];
    // A[0] = 5;
    // A[1] = 9;
    // A[2] = 6;
    // A[3] = 10;
    // A[4] = 12;
    // A[5] = 7;
    
    // int size = 6;
    // int index = 2;
    // int newElement = 15; //element to be inserted

    // if (size>A.length) {
    //     System.out.println("Array size is full, New element cannot be inserted");
    // } else if(index<0 || index>size) {
    //     System.out.println("invalid index operation");
    // } else {
    //     for(int i=size;i>index;i--){
    //         A[i] = A[i-1];
    //     }
    //     A[index] = newElement;//Insert the new element

    //     size++;

    //     System.out.println("Inserted Element: "+newElement);
    //     System.out.println("Array after insertion: ");
    //     for (int i=0;i<size;i++) {
    //         System.out.print(A[i]+",");
    //     }
    //     System.out.println("");
    // }
    


    //copying an array

    // int A[] = {1,2,3,4,5,6,7,8,9};
    // int B[] = new int[10];

    // for(int i=0; i<A.length;i++){
    //     B[i] = A[i];
    //     System.out.print(B[i]+",");
    // }
    
    // Reverse copying of an array

    // int A[] = {1,2,3,4,5,6,7,8,9};
    // int B[] = new int[10];

    // for(int i=A.length-1,j=0;i>=0;i--,j++){
    //     B[j] = A[i];
    //     System.out.print(B[j]+",");
    // }

    //Increasing size of an array

    // int A[] = {1,2,3,4,5};

    // int B[] = new int[2 * A.length];

    // for (int i = 0; i < A.length; i++) {
    //     B[i] = A[i];
    // }
    // A = B;
    // B = null;

    // for (int x : A) {
    //     System.out.print(x+",");
    // }

    //2-D Arrays in java

    // int A[][] = new int[5][5];
    // int B[][] = {{1,2,3},{4,5,6},{7,8,9}};

    // for(int i=0;i<B.length;i++){
    //     for (int j = 0; j < B[0].length; j++) {
    //         System.out.print(B[i][j]+" ");
    //     }
    //     System.out.println("");
    // }

    //2-d arrays using for-each loop

    // int A[][] = {{1,2,3},{4,5,6},{7,8,9}};

    // for (int x[]:A) {
    //     for (int y : x) {
    //         System.out.print(y+" ");
    //     }
    //     System.out.println("");
    // }

    //2-d jagged arrays

    // int A[][];
    // A = new int [3][];
    // A[0] = new int[5];
    // A[1] = new int[3];
    // A[2] = new int[8];

    // for (int i = 0; i < A.length; i++) {
    //     for (int j = 0; j < A[i].length; j++) {
    //         System.out.print(A[i][j]+" ");
    //     }
    //     System.out.println("");
    // }

    //Addition of 2 matrices

    // int A[][] = {{1,2,3},{1,2,3},{1,2,3}};
    // int B[][] = {{1,2,3},{1,2,3},{1,2,3}};
    // int C[][] = new int[3][3];

    // for (int i = 0; i < A.length; i++) {
    //     for (int j = 0; j < A[i].length; j++) {
    //         C[i][j] = A[i][j] + B[i][j];
    //         System.out.print(C[i][j]+" ");
    //     }
    //     System.out.println("");
    // }

    //multiplication of 2 matrices

    // int A[][] = {{1,2,3},{1,2,3},{1,2,3}};
    // int B[][] = {{1,0,0},{0,1,0},{0,0,1}};
    // int C[][] = new int[3][3];

    // for (int i = 0; i < 3; i++) {
    //     for (int j = 0; j < 3; j++) {
    //         C[i][j] = 0;
    //         for (int k = 0; k < 3; k++) {
    //             C[i][j] = C[i][j] + A[i][k] * B[k][j];
    //         }
    //     }   
    // }
    // for (int x[]:C) {
    //     for (int y:x) {
    //         System.out.print(y+" ");
    //     }
    //     System.out.println("");
    // }

    }
}