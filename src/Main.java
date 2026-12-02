public class Main {
     public static void test(){
          Point origo = new Point(0, 0);
          Point point1 = new Point(3, 4);
          Point point2 = new Point(-3, -4);

          System.out.println("Origo 1: " + (point1.distanceTo(origo) == 5));
          System.out.println("Origo 2: " + (point2.distanceTo(origo) == 5));

          point1.moveBy(0, 3);
          System.out.println("Y pos 1: " + (point1.getY() == 7));

          point1.moveBy(-3, 0);
          System.out.println("X pos 1: " + (point1.getX() == 0));

          Point point3 = new Point(-1, -1);
          Point point4 = new Point(2, 2);
          Line line1 = new Line(point3, point4);
          System.out.println("Line length 1: " + (line1.length() == Math.sqrt(18)));

          line1.extendFactor(2);
          System.out.println("Line length 2: " + (line1.length() == Math.sqrt(72)));

          Point point5 = new Point(3, 3);
          Point point6 = new Point(5, 0);
          Line line2 = new Line(origo, point5);
          Line line3 = new Line(origo, point6);

          System.out.println("Line parallel 1: " + (line2.isParallel(line1) == true));
          System.out.println("Line parallel 2: " + (line3.isParallel(line1) == false));

          RightAngledTriangle rta = new RightAngledTriangle(new Point(1, 1), 3, 4);
          Point[] points = rta.getPoints();
          System.out.println("Triangle corner 1: " + (points[0].getX() == 1 && points[0].getY() == 1));
          System.out.println("Triangle corner 2: " + (points[1].getX() == 1 && points[1].getY() == 4));
          System.out.println("Triangle corner 3: " + (points[2].getX() == 5 && points[2].getY() == 1));
          System.out.println("Triangle circumference: " + (rta.circumference() == 12));
          System.out.println("Triangle area: " + (rta.area() == 6));
          System.out.println(rta);
          System.out.println("-----------------------------------------------------------------------");
     }

     static void main(String[] args) {
          test();
          EquilateralTriangle equiTriangle = new EquilateralTriangle(new Point(0, 0), 5);
          System.out.println(equiTriangle);
     }
}