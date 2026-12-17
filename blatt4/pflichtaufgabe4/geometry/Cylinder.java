package geometry;

public class Cylinder extends Circle {
	protected double height;

        //Konstruktor
	public Cylinder(String color, double radius, double height) {
		super(color, radius);
		this.height = height;
	}
	
	public double volume() {
		return height * super.area();
	}
	
	@Override
	public double area() {
		return 2 * super.area() + height * super.perimeter();
	}
	
	@Override
	public String toString() {
		return String.format("Zylinder, Farbe: %s, Hoehe: %.2f, Oberflaeche: %.2f, Volumen: %.2f", getColor(), height, area(), volume());
	}
}
