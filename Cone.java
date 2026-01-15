public class Cone extends Shape {

    private double radius;
    private double height;

    // Constructor
    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    @Override
    public double surface_area() {
        double slantHeight = Math.sqrt(Math.pow(radius, 2) + Math.pow(height, 2));
        return Math.PI * radius * (radius + slantHeight);
    
    }

    @Override
    public double volume() {
        return (1.0 / 3.0) * Math.PI * radius * height;
    }

        @Override
        public String toString() {
            return "Cone\n" + super.toString();
        }
    }