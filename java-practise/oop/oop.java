public class oop{
    public static void main(String[] args) {
        // Circle c1 = new Circle();
        // c1.radius = 7;
        // System.out.println("Area - "+c1.area());
        // System.out.println("Perimeter - "+c1.perimeter());
        // System.out.println("Circumference - "+c1.circumference());


        // Rectangle r=new Rectangle();
        // r.length=10.5;
        // r.breadth=5.5;
        // System.out.println("Area -"+r.area());
        // System.out.println("perimeter -"+r.perimeter());
        // System.out.println("Is it a Square -"+r.isSquare());

        // Student s=new Student();
        // s.rollNo =311021106062L;
        // s.name="Raghavan";
        // s.course="Electronics";
        // s.m1=100;
        // s.m2=100;
        // s.m3=100;

        // System.out.println("Total - "+s.total());
        // System.out.println("Average - "+s.average());
        // System.out.println("Grade - "+s.grade());

        // //Data Hiding
        // Rectangle1 r1 = new Rectangle1();
        // r1.setLength(10);
        // r1.setBreadth(5);

        // System.out.println(r1.getLength());
        // System.out.println(r1.getBreadth());

        // //constructors

        // Rectangle2 r2 = new Rectangle2();
        // Rectangle2 r22 = new Rectangle2(10,5);
        // System.out.println(r2.getLength()+r2.getBreadth());
        // System.out.println(r22.getLength()+r22.getBreadth());


        // Cylinder c=new Cylinder();
        // c.setHeight(10);
        // c.setRadius(7);
        // c.setDimensions(10, 7);
        
        // System.out.println("LidArea "+c.lidArea());
        // System.out.println("Circumference "+c.perimeter());
        // System.out.println("totalSurfaceArea "+c.drumArea());
        // System.out.println("Volume "+c.volume());
        // System.out.println("Height"+c.getHeight());
        // System.out.println("Radius"+c.getRadius());

        // Product p1 = new Product();
        // p1.setItemNo(1);
        // p1.setName("eraser");
        // p1.setPrice(5);
        // p1.setQuantity(100);
        // System.out.println("/// Product Details ///");
        // System.out.println("ItemNo:"+p1.getItemNo());
        // System.out.println("Name:"+p1.getName());
        // System.out.println("Price:Rs."+p1.getPrice());
        // System.out.println("Quantity:"+p1.getQuantity());

        //array of objects 

        // Subject subs[]=new Subject[3];
        // subs[0]=new Subject("s101","DS",90,100);
        // subs[1]=new Subject("s102","Algorithms",87,100);
        // subs[2]=new Subject("s103","Operating Systems",95,100);

        // Subject s1 = new Subject("s101", "Data Structures", 85, 100);
        // Subject s2 = new Subject("s102", "Algorithms", 75, 100);
        // Subject s3 = new Subject("s103", "Operating Systems", 65, 100);
        
        // Student1 student = new Student1("R001", "John Doe", "Computer Science", s1, s2, s3);
        
        // System.out.println(student);

    //     String S ="raghavan";
    //     StringBuilder rev = new StringBuilder();

    //     for(int i=S.length()-1;i>=0;i--){
    //         rev.append(S.charAt(i));
    //     }

    //     System.out.println(rev);           
    }
}

class Circle{
    public double radius;

    public double area(){
        return Math.PI*radius*radius;
    }

    public double perimeter(){
        return 2*Math.PI*radius;
    }

    public double circumference(){
        return perimeter();
    }

}


class Rectangle
{
    public double length;
    public double breadth;
    
    public double area()
    {
        return length*breadth;
    }
    
    public double perimeter()
    {
        return 2*(length+breadth);
    }
    
    public boolean isSquare()
    {
        if(length==breadth)
            return true;
        else
            return false;
    }
    
}
class Student {

    public long rollNo;
    public String name;
    public String course;
    public int m1,m2,m3;

    public int total(){
        return (m1+m2+m3);
    }

    public int average(){
        return (m1+m2+m3)/3;
    }

    public String grade(){
        if (average()>60) {
            return "Grade-A";
        } else {
            return "Grade-B";
        }

    }
}

class Rectangle1{
    private int length;
    private int breadth;

    public int getLength(){
        return length;
    }

    public void setLength(int l){
        if(l>0)
            length = l;
        else
            length = 0;
    }

    public int getBreadth(){
        return breadth;
    }

    public void setBreadth(int b){
        if(b>0)
            breadth = b;
        else 
            breadth = 0;
    }
}

class Rectangle2{

    private double length;
    private double breadth;

    public Rectangle2(){
        length = 1;
        breadth = 1;
    }

    public Rectangle2(double l,double b){
        length = l;
        breadth = b;
    }

    public Rectangle2(double s){
        length = breadth = s;
    }

    public double getLength(){
        return length;
    }

    public double getBreadth(){
        return breadth;
    }
}

class Cylinder
{
    private int radius;
    private int height;
    
    public Cylinder()
    {
        radius=height=1;
    }
    public Cylinder(int r,int h)
    {
        radius=r;
        height=h;
    }
    public int getHeight()
    {
        return height;
    }
    public int getRadius()
    {
        return radius;
    }
    
    public void setHeight(int h)
    {
        if(h>=0)
            height=h;
        else
            height=0;
    }
    public void setRadius(int r)
    {
        if(r>=0)
            radius=r;
        else
            radius=0;
    }
    public void setDimensions(int h,int r)
    {
        height=h;
        radius=r;
    }
    
    public double lidArea()
    {
        return Math.PI*radius*radius;
    }
    public double perimeter()
    {
        return 2*Math.PI*radius;
    }
    public double drumArea()
    {
        return 2*lidArea()+perimeter()*height;
    }
    public double volume()
    {
        return lidArea()*height;
    }
}


//array of objects

class Subject
{
    private String subID;
    private String name;
    private int maxMarks;
    private int marksObtained;

    public Subject(String subID,String name,int marksObtained,int maxMarks)
    {
        this.subID = subID;
        this.name = name;
        this.marksObtained = marksObtained;
        this.maxMarks = maxMarks;
    }

    boolean isQualified()
    {
        return marksObtained >= maxMarks/40;
    }

    public String toString()
    {
        return "\n SubjectId: "+subID+"\n Name: "+name+"\n marksObtained: "+marksObtained+"\n MaxMarks: "+maxMarks;
    }
}

class Student1
{
    private String rollNo;
    private String name;
    private String department;
    private Subject[] subjects;

    public Student1(String rollNo,String name,String department,Subject ...subjects)
    {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
        this.subjects = subjects;
    }

    public String toString()
    {
       String result = "\n rollNumber: "+rollNo+"\n Name: "+name+"\n Department: "+department+"\n Subjects: \n";

       for (Subject subject : subjects) {
            result += subject +"\n";
       }
       return result;
    }
}


class Product{
    private int itemNo;
    private String name;
    private double price;
    private int quantity;


    public int getItemNo(){
        return itemNo;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }

    public int getQuantity(){
        return quantity;
    }

    public void setItemNo(int itemNum){
        itemNo = itemNum;
    }

    public void setName(String itemName){
        name = itemName;
    }

    public void setPrice(double itemPrice){
        price = itemPrice;
    }

    public void setQuantity(int itemQuantity){
        quantity = itemQuantity;
    }

}

