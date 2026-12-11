import java.util.ArrayList;

public class ScaleneTriangle extends Triangle{
    ScaleneTriangle(Point point1, Point point2, Point point3){
        points[0] = point1;
        points[1] = point2;
        points[2] = point3;
        createLines();
        if (!isUnique()){
            System.out.println("SCALENE TRIANGLE NOT UNIQUE");
            points[0].moveTo(0, 0);
            points[1].moveTo(0, 1);
            points[2].moveTo(2, 0);
        }
    }

    private boolean isUnique(){
        ArrayList<Double> existing = new ArrayList<Double>();
        for (Line line : lines)
        {
            if (existing.contains(line.length())){
                return false;
            }
            else {
                existing.add(line.length());
            }
        }
        return true;
    }

    @Override
    public String toString(){
        return "Scalene Triangle\n" + super.toString();
    }
}
