import java.util.Arrays;

public abstract class Triangle extends Polygon{
    // Constructors
    public Triangle(){
        points = new Point[3];
        lines = new Line[3];
        points[0] = new Point(0, 0);
        points[1] = new Point(1, 0);
        points[2] = new Point(0, 1);
        createLines();
    }

    // Computations
    private double[] sortedLineLengths(){
        double[] lineLengths = new double[3];
        for (int i=0; i<lines.length; i++){
            lineLengths[i] = lines[i].length();
        }
        Arrays.sort(lineLengths);
        return lineLengths;
    }

    @Override
    public double area(){
        double s = this.circumference()/2;
        double a = lines[0].length();
        double b = lines[1].length();
        double c = lines[2].length();
        return Math.sqrt(s*(s-a)*(s-b)*(s-c));
    }

    public boolean isSimilar(Triangle other){
        double[] lineLengths = sortedLineLengths();
        double[] otherLineLengths = other.sortedLineLengths();
        double[] ratios = new double[3];
        for (int i=0; i<lineLengths.length; i++){
            ratios[i] = lineLengths[i] / otherLineLengths[i];
        }
        return ratios[0] == ratios[1] && ratios[1] == ratios[2];
    }

    public boolean isCongruent(Triangle other){
        double[] lineLengths = sortedLineLengths();
        double[] otherLineLengths = other.sortedLineLengths();
        for (int i=0; i<lineLengths.length; i++){
            if (lineLengths[i] != otherLineLengths[i]){
                return false;
            }
        }
        return true;
    }

    // Debug
}
