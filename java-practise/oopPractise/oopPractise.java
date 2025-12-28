import java.util.*;

public class oopPractise
{
    public static void main(String[] args) {

        //ENCAPSULATION

        // BankAccount ba1 = new BankAccount("A72311", "Mike", 1000);
        // BankAccount ba2 = new BankAccount("A82311", "Kito", 100);

        // System.out.println(ba1.getAccountNumber());
        // System.out.println(ba1.getName());
        // System.out.println(ba2.setBalance(5000));

        
        //INHERITANCE

        // Car mycar = new Car(150, 10, 4);
        // mycar.displayInfo();
        // mycar.reFuel(500);

        // Car anotheCar = new Car(170, 1000, 5);
        // anotheCar.displayInfo();


        //POLYMORPHISM

        //METHOD-OVERLOADING

        // Calculator c1 = new Calculator(3, 5);
        // Calculator c2 = new Calculator(1, 2, 3);
        // Calculator c3 = new Calculator(1.3, 1.5, 1.2);

        //METHOD-OVERRIDING & DYNAMIC-METHOD-DISPATCH

        // Animal a1 = new Animal();
        // a1.makeSound();
        // Animal b1 = new Dog();
        // b1.makeSound();
        // Animal c1 = new Cat();
        // c1.makeSound();


        //ABSTRACTION

        // Shape rect = new Rectangle(10, 5);
        // System.out.println(rect.calculateArea());
        // Shape circle = new Circle(1);
        // System.out.println(circle.calculateArea());


        //INTERFACE

        MusicPlayer mp = new MusicPlayer();
        mp.play();
        VideoPlayer vp = new VideoPlayer();
        vp.play();
        
    }
}

//Encapsulation
class BankAccount
{
    private String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accNum,String name,double balance){
        this.accountNumber = accNum;
        this.ownerName = name;
        this.balance = balance;
    }

    public String getAccountNumber(){
        return accountNumber;
    }

    public String getName(){
        return ownerName;
    }

    public double getBalance(){
        return balance;
    }

    public double setBalance(double amount){
        if (amount>0) {
            balance += amount;
        } 
        return balance;
    }
}

//Inheritance

class Vehicle
{
    private int speed;
    private int fuel;

    public Vehicle(int speed,int fuel){
        this.speed = speed;
        this.fuel = fuel;
    }

    public int getSpeed(){
        return speed;
    }

    public int getFuel(){
        return fuel;
    }

    public void reFuel(int addFuel){
        if (fuel<500) {
            System.out.println("FUEL is low... | Refilling...");
            fuel += addFuel;
            System.out.println("Refueled! | Current Fuel level : "+fuel);
        } else {
            System.out.println("Fuel is sufficient...");
        }
    }

    public void displayInfo(){
        System.out.println("The vehicles current speed is "+getSpeed()+" and the vehicle as a fuel of "+getFuel());
    }
}

class Car extends Vehicle
{
    private int numOfSeats;

    public Car(int speed,int fuel,int numSeat){
        super(speed,fuel);
        this.numOfSeats = numSeat;
    }


    public void displayInfo(){
        super.displayInfo();
        System.out.println("The vehicle as a seating capacity of "+ numOfSeats);

    }

}


//POLYMORPHISM

//METHOD-OVERLOADING

class Calculator
{
    public Calculator(int a,int b){
        int add = a + b;
        System.out.println(add);
    }

    public Calculator(int a,int b,int c){
        int add = a + b + c;
        System.out.println(add);
    }

    public Calculator(double a,double b,double c){
        double add = a + b + c;
        System.out.println(add);
    }
}


//METHOD-OVERRIDING & DYNAMIC-METHOD-DISPATCH

class Animal
{
    public void makeSound(){
        System.out.println("ANIMALS MAKE SOUND...");
    }
}

class Dog extends Animal
{
    public void makeSound(){
        System.out.println("DOGS BARK...");
    }
}

class Cat extends Animal
{
    public void makeSound(){
        System.out.println("CATS MEOW...");
    }
}


//ABSTRACT CLASS

abstract class Shape
{
    public int radius,length,breadth;
    abstract double calculateArea();

}

class Rectangle extends Shape
{

    public Rectangle(int l,int b){
        this.length = l;
        this.breadth = b;
    }

    public double calculateArea(){
        return length*breadth;
    }
}

class Circle extends Shape
{
    public Circle(int r){
        this.radius = r;
    }

    public double calculateArea(){
        return Math.PI*radius*radius;
    }
}


interface Playable
{
    void play();
}

class MusicPlayer implements Playable
{
    public void play(){
        System.out.println("The Music is playing...");
    }
}

class VideoPlayer implements Playable
{
    public void play(){
        System.out.println("The Video is Playing...");
    }
}