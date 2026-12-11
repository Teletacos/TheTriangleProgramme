public class Point implements Transformable{
    private double x;
    private double y;

    // Constructors
    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }

    public Point(Point point){
        this.x = point.x;
        this.y = point.y;
    }

    // Computations
    public double distanceTo(Point point){
        return Math.hypot(point.x - x, point.y - y);
    }

    public Point midpoint(Point point){
        return new Point((x+point.x)/2, (y+point.y)/2);
    }

    // Transformations
    @Override
    public void moveBy(double x, double y){
        this.x += x;
        this.y += y;
    }

    @Override
    public void moveTo(double x, double y){
        this.x = x;
        this.y = y;
    }

    @Override
    public void moveTo(Point point){
        x = point.x;
        y = point.y;
    }

    @Override
    public void rotateAround(Point pivot, double angle){
        double offsetX = x - pivot.x;
        double offsetY = y - pivot.y;
        double currentAngle = Math.atan2(offsetY, offsetX);
        double distance = Math.hypot(offsetX, offsetY);
        double newAngle = currentAngle + angle;
        double deltaX = Math.cos(newAngle) * distance;
        double deltaY = Math.sin(newAngle) * distance;
        moveTo(pivot.x + deltaX, pivot.y + deltaY);
    }

    @Override
    public void reflect(Line line){
        double lineLength = line.length();
        double lineUnitX = line.deltaX() / lineLength;
        double lineUnitY = line.deltaY() / lineLength;
        double lineUnitXPerpendicular = -lineUnitY;
        double lineUnitYPerpendicular = lineUnitX;

        double dot = lineUnitX * x + lineUnitY * y;
        double dotPerpendicular = lineUnitXPerpendicular * x + lineUnitYPerpendicular * y;
        x = dot * lineUnitX - dotPerpendicular * lineUnitXPerpendicular;
        y = dot * lineUnitY - dotPerpendicular * lineUnitYPerpendicular;
    }

    // Getters
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // Print
    @Override
    public String toString(){
        return "Point: (" + MathExtras.rtd(x, 2) + ", " + MathExtras.rtd(y, 2) + ")";
    }
}
