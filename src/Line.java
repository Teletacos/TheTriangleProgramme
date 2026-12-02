public class Line implements Transformable {
    private Point startPoint;
    private Point endPoint;

    // Constructors
    public Line(Point startPoint, Point endPoint){
        this.startPoint = new Point(startPoint);
        this.endPoint = new Point(endPoint);
    }

    public Line(double x1, double y1, double x2, double y2){
        this.startPoint = new Point(x1, y1);
        this.endPoint = new Point(x2, y2);
    }


    // Computations
    public double deltaX(){
        return endPoint.getX() - startPoint.getX();
    }

    public double deltaY(){
        return endPoint.getY() - startPoint.getY();
    }

    public double length(){
        return startPoint.distanceTo(endPoint);
    }

    public Point center(){
        return startPoint.midpoint(endPoint);
    }

    public double angle(){
        double deltaX = this.deltaX();
        double deltaY = this.deltaY();
        return Math.atan2(deltaY, deltaX);
    }

    public double slope(){
        if (this.deltaX() == 0){
            return Double.MAX_VALUE;
        }
        return this.deltaY()/this.deltaX();
    }

    public boolean isParallel(Line other){;
        return slope() == other.slope();
    }

    public boolean isPerpendicular(Line other){;
        return slope() * other.slope() == -1;
    }


    // Transformations
    @Override
    public void moveBy(double x, double y){
        startPoint.moveBy(x, y);
        endPoint.moveBy(x, y);
    }

    @Override
    public void moveTo(double x, double y){
        Point center = center();
        double deltaX = x - center.getX();
        double deltaY = y - center.getY();
        moveBy(deltaX, deltaY);
    }

    @Override
    public void moveTo(Point point){
        moveTo(point.getX(), point.getY());
    }

    @Override
    public void rotateAround(Point pivot, double angle){
        startPoint.rotateAround(pivot, angle);
        endPoint.rotateAround(pivot, angle);
    }

    @Override
    public void reflect(Line line){
        startPoint.reflect(line);
        endPoint.reflect(line);
    }

    public void extendFactor(double factor){;
        double x = this.startPoint.getX() + deltaX() * factor;
        double y = this.startPoint.getY() + deltaY() * factor;
        this.endPoint.moveTo(x, y);
    }

    public void extendLength(double distance){;
        double angle = angle();
        double deltaX = Math.cos(angle) * distance;
        double deltaY = Math.sin(angle) * distance;
        this.endPoint.moveBy(deltaX, deltaY);
    }


    // Getters
    public Point getStartPoint() {
        return startPoint;
    }

    public Point getEndPoint() {
        return endPoint;
    }

    // Print

    @Override
    public String toString(){
        String output = "Line: " + startPoint.toString() + " - " + endPoint.toString();
        return output;
    }
}
