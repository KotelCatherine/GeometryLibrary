package ru.itk;

public class Cylinder {

    private double radius;
    private double height;

    public Cylinder(double radius, double height) {

        this.radius = radius;
        this.height = height;

    }

    public double getVolume() {
        return Math.PI * radius * radius * height;
    }

    public double getSurfaceArea() {

        double baseArea = Math.PI * radius * radius;
        double lateralArea = 2 * Math.PI * radius * height;

        return 2 * baseArea + lateralArea;

    }

}
