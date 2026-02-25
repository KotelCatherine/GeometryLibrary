package ru.itk;

public class GeometryUtils {

    public static double centimetersToMeters(double cm) {
        return cm / 100;
    }

    public static double metersToCentimeters(double m) {
        return m * 100;
    }

    public static boolean isTriangleRight(Triangle triangle, double[] sides) {

        double a = sides[0];
        double b = sides[1];
        double c = sides[2];

        return Math.abs(c*c - (a*a + b*b)) < 0.0001;

    }

}
