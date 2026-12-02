import java.util.ArrayList;

public class ScaleneTriangle extends Triangle{
    ScaleneTriangle(Point point1, Point point2, Point point3){
        points[0].moveTo(point1);
        points[1].moveTo(point2);
        points[2].moveTo(point3);
        ensureUniqueLines();
    }

    private void ensureUniqueLines(){
        for (int i=0; i<3; i++){
            Line line = lines[i];
            for (int j=0; j<3; j++){
                Line otherLine = lines[j];
                if (line != otherLine){
                    if (line.length() == otherLine.length()){
                        otherLine.extendLength(1);
                    }
                }
            }
        }
    }

    @Override
    public String toString(){
        return "Scalene Triangle: \n" + super.toString();
    }
}
