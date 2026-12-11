public class RightAngledTriangle extends Triangle{
    RightAngledTriangle(Point rightAngleCorner, double sideLengthTop, double sideLengthBottom){
        points[0] = rightAngleCorner;
        points[1].moveTo(rightAngleCorner.getX(), rightAngleCorner.getY() + sideLengthTop);
        points[2].moveTo(rightAngleCorner.getX() + sideLengthBottom, rightAngleCorner.getY());
        createLines();
    }

    @Override
    public String toString(){
        return "Right Angle Triangle\n" + super.toString();
    }
}
