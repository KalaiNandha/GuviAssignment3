package oops;

public class Circle {

	private double radius;
	
	public Circle() {
		this.radius=1.0;
	}
	
	public Circle(double radius) {
		this.radius=radius;
	}
	
	public double calculateCircumference() {
		return 2* Math.PI * radius;
	}
	
	public double getRadius() {
		return radius;
	}
	
	public void setRadius(double radius) {
		this.radius=radius;
	}
	
	public static void main(String[] args) {
		
		
		
		Circle d =new Circle(12.0);
		System.out.println("Default Circle:");
		System.out.println("Radius: " + d.getRadius());
		System.out.println("Circumference: " + d.calculateCircumference());
		
		Circle c =new Circle(12.0);
		System.out.println("Custom Circle:");
		System.out.println("Radius: " + c.getRadius());
		System.out.println("Circumference: " + c.calculateCircumference());


		
		
		
	}

}
