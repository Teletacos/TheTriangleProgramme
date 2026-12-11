public class IsoscelesTriangle extends Triangle{
    IsoscelesTriangle(Point leftCorner, double base, double height){
        points[0] = leftCorner;
        points[1].moveTo(leftCorner.getX() + base, leftCorner.getY());
        points[2].moveTo(leftCorner.getX() + base/2, leftCorner.getY() + height);
        createLines();
    }

    @Override
    public String toString(){
        return "Isosceles Triangle\n" + super.toString();
    }
}
