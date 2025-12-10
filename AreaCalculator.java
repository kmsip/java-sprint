package sprint;

public class AreaCalculator {
    public static double calculateArea(double squareSide) {

        double squareArea = squareSide * squareSide;
        return Math.round(squareArea * 100.0) / 100.0; // ümardab 2 komakohani, .0 on OLULINE
    }

    public static double calculateArea(double rectangleLength, double rectangleHeight) {

        double rectangleArea = rectangleHeight * rectangleLength;
        return Math.round(rectangleArea * 100) / 100.0;

    }

    public static double calculateArea(double radius, boolean yesCircle) {
        double circleArea = 0;
        double invalidCircleArea = Double.NaN;
        if (yesCircle) {
            circleArea = Math.pow(radius, 2) * Math.PI;
        } else {
            return invalidCircleArea;
        }
        return Math.round(circleArea * 100) / 100.0;

    }

}
