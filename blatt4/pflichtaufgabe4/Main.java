// Ab hier soll alles wie auf dem Aufgabenblatt beschrieben implementiert werden.
import geometry.Shape;
import geometry.Circle;
import geometry.Cylinder;

public class Main{
    static void main(){
        Circle c1 = new Circle("Rot", 1.0);
        Circle c2 = new Circle("Blau", 2.5);
        Cylinder z1 = new Cylinder("Gruen", 1.0, 2.0);
        Cylinder z2 = new Cylinder("Gelb", 3.0, 5.0);
        Shape[] shapes = {c1, c2, z1, z2};
        for (Shape shape : shapes){
            IO.println(shape);
        }
    } 
}
