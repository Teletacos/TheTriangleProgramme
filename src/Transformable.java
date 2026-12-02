public interface Transformable {
    public void moveBy(double x, double y);
    public void moveTo(double x, double y);
    public void moveTo(Point point);
    public void rotateAround(Point pivot, double angle);
    public void reflect(Line line);
}