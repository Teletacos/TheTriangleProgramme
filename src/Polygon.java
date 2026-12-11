public abstract class Polygon extends Shape {
    protected Point[] points;
    protected Line[] lines;

    // Construction
    protected void createLines(){
        for (int i=0; i<points.length; i++){
            int next = (i+1)%points.length;
            lines[i] = new Line(points[i], points[next]);
        }
    }

    // Computations
    @Override
    public double circumference(){
        double total = 0;
        for (Line line : lines){
            total += line.length();
        }
        return total;
    }

    @Override
    public Point center(){
        double xSum = 0;
        double ySum = 0;
        for (Point point : points){
            xSum += point.getX();
            ySum += point.getY();
        }
        return new Point(xSum/points.length, ySum/points.length);
    }

    public double[] degreeAngles(){
        double [] angles = new double[points.length];

        for (int i=0; i<points.length; i++){
            int next = Math.floorMod(i+1, points.length);
            int prev = Math.floorMod(i-1, points.length);
            Line nextLine = new Line(points[i], points[next]);
            Line prevLine = new Line(points[i], points[prev]);
            angles[i] = Math.toDegrees(Math.abs(nextLine.angle() - prevLine.angle()));
        }

        return angles;
    }

    // Transformations
    @Override
    public void moveBy(double x, double y){
        for (Point point : points){
            point.moveBy(x, y);
        }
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
        for (Point point : points){
            point.rotateAround(pivot, angle);
        }
    }

    @Override
    public void reflect(Line line){
        for (Point point : points){
            point.reflect(line);
        }
    }

    @Override
    public void scale(double factor){
        for (Line line : lines){
            line.extendFactor(factor);
        }
    }

    // Getters
    public Point[] getPoints() {
        return points;
    }

    public Line[] getLines() {
        return lines;
    }

    // Print
    @Override
    public String toString(){
        String output = "";
        for (Line line : lines){
            output += "\t" + line.toString() + "\n";
        }

        output += "\t" + "Angles: ";
        for (double angle : degreeAngles()){
            output += MathExtras.rtd(angle, 2) + "° ";
        }
        return output;
    }
}
