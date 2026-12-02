public abstract class Shape implements Transformable {
    // Computations
    public abstract double circumference();
    public abstract double area();
    public abstract Point center();

    //Transformations
    public abstract void scale(double factor);
}
