import java.util.*;

class Student
{
    int age;
    String name;
    public Student(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public String toString() {
        return "Student [age=" + age + ", name=" + name + "]";
    }
}


class comparator
{
    public static void main(String[] args) {
        
        Comparator<Student> com = new Comparator<Student>() {
            public int compare(Student i, Student j){
                if (i.age > j.age) {
                    return 1;
                } else {
                    return -1;
                }
            }
        };

        Comparator<Student> com1 = (i,j) -> i.age>j.age?1:-1;  
        

        List<Student> stud = new ArrayList<>();

        stud.add(new Student(15, "abdul"));
        stud.add(new Student(11,"riyaz"));
        stud.add(new Student(23, "akash"));
        stud.add(new Student(22, "tharun")); 

        Collections.sort(stud,com1);
        for (Student s : stud) {
            System.out.println(s);
        }
    }
}