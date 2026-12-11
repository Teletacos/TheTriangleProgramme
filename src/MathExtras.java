public class MathExtras {
    public static double rtd(double value, int decimals){
        return Math.round(value * Math.pow(10, decimals)) / Math.pow(10, decimals);
    }
}
