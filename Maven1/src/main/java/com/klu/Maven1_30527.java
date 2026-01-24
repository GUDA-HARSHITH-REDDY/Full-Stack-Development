package com.klu;
class Vehicle 
{
    void move() 
    {
        System.out.println("Vehicle is Moving");
    }
}
class Car extends Vehicle 
{
    void drive() 
    {
        System.out.println("I am driving the car");
    }
}
class ElectricCar extends Car 
{
    void charge()
    {
        System.out.println("I am in the electric car");
    }
}
public class Maven1_30527 {
	 public static void main(String[] args) {

	        ElectricCar vk = new ElectricCar();

	        vk.move();   
	        vk.drive();   
	        vk.charge();  
	    }
}
