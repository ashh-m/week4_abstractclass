public class ShapeArray {

    public static void main(String[] args) {
        Shape[] shapeArray ={
            new Sphere(5.0),
            new Cylinder(3.0, 7.0),
            new Cone(3.0, 4.0)
        };
        
        for (Shape s : shapeArray) {
            System.out.println(s);
            System.out.println();
        }
    }
}