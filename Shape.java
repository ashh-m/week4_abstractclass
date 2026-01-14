 public abstract class Shape {
    public abstract double surface_area();
    public abstract double volume();
    
    // Override the toString method to display surface area and volume
    @Override
    public String toString() {
        return String.format(
            "Surface Area: %.2f\nVolume: %.2f", 
            surface_area(), volume()
        );
    }
}