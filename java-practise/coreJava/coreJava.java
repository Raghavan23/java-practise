import java.util.*;

class coreJava
{
    public static void main(String[] args) {

        //2-D Arrays

        // int[][] arr = new int[3][4];

        // for (int i = 0; i < 3; i++) {
        //     for (int j = 0; j < 4; j++) {
        //         arr[i][j] = (int)(Math.random()*10);
        //     }
        // }

        // for (int i = 0; i < 3; i++) {
        //     for (int j = 0; j < 4; j++) {
        //         System.out.print(arr[i][j]+" ");
        //     }
        //     System.out.println();
        // }

        // jagged array

        // int nums[][] = new int[3][]; 

        // nums[0] = new int[4];
        // nums[1] = new int[3];
        // nums[2] = new int[2];

        // for (int i = 0; i < nums.length; i++) {
        //     for (int j = 0; j < nums[i].length; j++) {
        //         nums[i][j] = (int)(Math.random()*10);
        //     }
        // }

        // for (int[] num : nums) {
        //     for (int m : num) {
        //         System.out.print(m+" ");
        //     }
        //     System.out.println();
        // }

        Students s1 = new Students(1, "Navin", 70);
        Students s2 = new Students(2, "Krishna", 80);
        Students s3 = new Students(3, "Arun", 90);

        Students students[] = new Students[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i].rollNo+" : "+students[i].name+" : "+students[i].marks);
        }
    }
}


class Students
{
    public int rollNo;
    public String name;
    public int marks;

    public Students(int rollNo,String name, int marks){
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }
}