public class inheritance{
    public static void main(String[] args) {
        // SavingsAccount SA1 = new SavingsAccount("R238", "kito", "23,round tunnel street,Colorado", "23238888", "23-11-2003");
        // SA1.deposit(8000);
        // SavingsAccount SA2 = new SavingsAccount("K823", "Mikey", "8,LakeView road,chicago", "88238823", "08-02-2005");
        // SA2.deposit(2300);
        // SA1.getFullDetails();
        // SA2.getFullDetails();

        //method-overRiding
        // Super su = new Super();
        // su.Display();

        // Sub sb = new Sub();
        // sb.Display();

        //DYnamic Method Dispatch
        // Super su = new Sub();
        // su.Display();

        //practising method-overRiding

        // TV t = new TV();
        // t.changeChannel();
        // t.changeVolume();

        // SmartTV st = new SmartTV();
        // st.changeChannel();
        // st.changeVolume();
        // st.Browse();

        //// SmartTV st1 = new TV(); -> cannot perform this operation
        ////since smartTV reference cant take TV object because SmartTV has browse
        //// methods, but those methods cant be called on TV; so it is incompatible

        // TV t1 = new SmartTV();

        // t1.changeChannel();
        // t1.changeVolume();
        //// t1.browse(); -> This method cant be performed because in method overRiding
        ////the already existing methods of TV only can be performed and other methods
        ////cant be performed.
        
        //abstract class practise

        // Rectangle r = new Rectangle();
        // r.length=10;
        // r.breadth=10;

        // Shape s = r;
        // System.out.println(s.area());

        //Interfaces

        // Test t = new My();
        // t.meth1();
        // t.meth2();

        // IMusicPlayer sp=new SmartPhone();
        // sp.play();
        // sp.stop();

        //Interface example

        // Store s = new Store();
        // Customer c1 = new Customer("John");
        // Customer c2 = new Customer("Doe");

        // s.register(c1);
        // s.register(c2);

        // s.inviteSale();

        StarBucks sb = new MyCafe();
        sb.openOutlet();
        sb.brewCoffee();

        MyCafe mc = new MyCafe();
        mc.billing();
        mc.offer();

        //Inner classes

        // Outer.Inner oi=new Outer().new Inner();
        // oi.innerDisplay();

        //SIngleTOn class

        // CoffeeMachine m1=CoffeeMachine.getInstance();
        // CoffeeMachine m2=CoffeeMachine.getInstance();
        // CoffeeMachine m3=CoffeeMachine.getInstance();
        
        // System.out.println(m1+" "+m2+" "+m3);
        // if(m1==m2 && m1==m3)
        //     System.out.println("Same");

        // Student s1 = new Student();
        // Student s2 = new Student();
        // Student s3 = new Student();

        // System.out.println(s1.getRollNo());
        // System.out.println(s2.getRollNo());
        // System.out.println(s3.getRollNo());
    }
}

class Account{
    private String accNo;
    private String name;
    private String address;
    private String phNo;
    private String dob;
    protected long balance;

    public Account(String accNo,String n,String add,String phNo,String dob)
    {
        this.accNo = accNo;
        this.name = n;
        this.address = add;
        this.phNo = phNo;
        this.dob = dob;
        balance = 0;
    }

    public String getAccNo(){return accNo;}
    public String getName(){return name;}
    public String getAddress(){return address;}
    public String getPhNo(){return phNo;}
    public long getBalance(){return balance;}
    public void getFullDetails(){
        System.out.println("\n AccNo: "+accNo+"\n Name: "+name+"\n Address: "+address+"\n phNo: "+phNo+"\n DOB: "+dob+"\n Balance: "+balance);
    }

    public void setAddress(String add)
    {
        address = add;
    }

    public void setPhNo(String phNo){
        this.phNo = phNo;
    }
}

class SavingsAccount extends Account
{
    public SavingsAccount(String accNo,String n,String add,String phNo,String dob)
    {
        super(accNo,n,add,phNo,dob);
    }

    public void deposit(long amt)
    {
        balance += amt;
    }

    public void withDraw(long amt)
    {
        balance -= amt;
    }
}

class LoanAccount extends Account
{
    public LoanAccount(String accNo,String n,String add,String phNo,String dob)
    {
        super(accNo, n, add, phNo, dob);
    }

    public void payEMI(long amt)
    {
        balance -= amt;
    }

    public void repay(long amt)
    {
        if(balance == amt)
            balance=0;
    }
}

class Super
{
    public void Display(){
        System.out.println("Hello");
    }
}

class Sub extends Super
{
    public void Display(){
        System.out.println("Hello,Welcome!");
    }
}


class TV{
    public void changeChannel(){
        System.out.println("TV channel is changed");
    }

    public void changeVolume(){
        System.out.println("TV volume is changed");
    }
}

class SmartTV extends TV
{
    public void changeChannel(){
        System.out.println("SmartTV channel is changed");
    }

    public void changeVolume(){
        System.out.println("SmartTV volume is changed");
    }

    public void Browse(){
        System.out.println("Smart Tv is Browsing");
    }

}


//Abstract Class

abstract class Shape
{
    abstract public double perimeter();
    abstract public double area();
}

class Circle extends Shape
{
    double radius;

    public double perimeter()
    {
        return 2*Math.PI*radius;
    }

    public double area()
    {
        return Math.PI*radius*radius;
    }
}

class Rectangle extends Shape
{
    public double length,breadth;

    public double perimeter()
    {
        return 2*(length+breadth);
    }

    public double area(){
        return length*breadth;
    }
}

//Interface

interface Test
{
    void meth1();
    void meth2();
}

class My implements Test
{
    public void meth1()
    {
        System.out.println("Meth1 of My class");
    }

    public void meth2()
    {
        System.out.println("Meth2 of My class");
    }

    public void meth3()
    {
        System.out.println("Meth3 of My class");
    }
}

class Phone 
{
    public void call() { System.out.println("Phone call"); }
    public void sms() { System.out.println("Phone sending SMS"); }
}

interface ICamera
{
    void click();
    void record();
}

interface IMusicPlayer
{
    void play();
    void stop();
}

class SmartPhone extends Phone implements ICamera,IMusicPlayer
{
    public void videoCall() { System.out.println("Smart Phone video calling"); }
   
    public void click() { System.out.println("Smart Phone Clicking Photo"); }
    public void record() { System.out.println("Smart Phone recording video"); }
    public void play() { System.out.println("Smart Phone playing music"); }
    public void stop() { System.out.println("Smart Phone stopped playing music"); }

}

interface Member
{
    void callBack();
}

class Store
{
    Member members[] = new Member[10];
    int count = 0;

    void register(Member m)
    {
        members[count++] = m;
    }

    void inviteSale()
    {
        for (int i = 0; i < count; i++) {
            members[i].callBack();
        }
    }
}

class Customer implements Member
{
    String name;

    Customer(String n){
        name = n;
    }

    public void callBack()
    {
        System.out.println("Ok,I will visit"+name);
    }
}

class Outer
{
    static int x=10;
    Inner i=new Inner();
    
    class Inner
    {
        int y=20;
        public void innerDisplay()
        {
            System.out.println(x+" "+y);
        }
    }
    
    public void outerDisplay()
    {
        
        i.innerDisplay();
        System.out.println(i.y);
        
    }
}

interface StarBucks
{
    void openOutlet();
    void brewCoffee();
}

class MyCafe implements StarBucks
{
    public void openOutlet(){System.out.println("The outlet is OPEN!");}
    public void brewCoffee(){System.out.println("Brew Coffee to Customer");}

    public void billing(){System.out.println("Generate a Bill after order is received.");}
    public void offer(){System.out.println("Offer can be availed on festive days!");}

}



//SingleTon class

class CoffeeMachine
{
    private float coffeeQty;
    private float sugarQty;
    private float milkQty;

    static private CoffeeMachine my= null;

    private CoffeeMachine()
    {
        coffeeQty = 1;
        sugarQty = 1;
        milkQty = 1;
    }

    public void fillMilk(float qty)
    {
        milkQty = qty;
    }

    public void sugarQty(float qty)
    {
        sugarQty = qty;
    }

    public float getCoffee(float qty)
    {
        return 0.15f*qty;
    }

    static CoffeeMachine getInstance()
    {
        if (my == null) 
            my = new CoffeeMachine();
        return my;
    }
}

class Student
{
    private String RollNo;
    private static int count = 1;

    private String assignRollNo()
    {
        String rno = "Univ-2023-"+count;
        count++;
        return rno;
    }

    Student()
    {
        RollNo = assignRollNo();
    }

    public String getRollNo()
    {
        return RollNo;
    }
}