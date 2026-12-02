public class RightAngledTriangle extends Triangle{
    RightAngledTriangle(Point rightAngleCorner, double sideLengthTop, double sideLengthBottom){
        points[0].moveTo(rightAngleCorner);
        points[1].moveTo(rightAngleCorner.getX(), rightAngleCorner.getY() + sideLengthTop);
        points[2].moveTo(rightAngleCorner.getX() + sideLengthBottom, rightAngleCorner.getY());
    }

    @Override
    public String toString(){
        return "Right Angle Triangle: \n" + super.toString();
    }
}
