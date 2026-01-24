package com.klu;
interface Drawable
{
    public  void draw();
}

class Circle implements Drawable 
{
    public void draw() 
    {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle implements Drawable 
{
    public void draw() 
    {
        System.out.println("Drawing a Rectangle");
    }
}
public class Maven2_30527 {
	public static void main(String[] args) {
	 Drawable d1 = new Circle();
     Drawable d2 = new Rectangle();

     d1.draw();
     d2.draw();
     
	}
}
