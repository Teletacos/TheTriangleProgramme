public class EquilateralTriangle extends Triangle{
    EquilateralTriangle(Point leftCorner, double sideLength){
        points[0] = leftCorner;
        points[1].moveTo(leftCorner.getX() + sideLength, leftCorner.getY());
        points[2].moveTo(leftCorner.getX() + sideLength * Math.cos(Math.PI/3), leftCorner.getY() + sideLength * Math.sin(Math.PI/3));
        createLines();
    }

    @Override
    public String toString(){
        return "Equilateral Triangle\n" + super.toString();
    }
}
