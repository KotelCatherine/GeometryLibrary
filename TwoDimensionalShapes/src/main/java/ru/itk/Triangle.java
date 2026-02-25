package ru.itk;

public class Triangle {

    private int a;
    private int b;
    private int c;

    public Triangle(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }

    public int getC() {
        return c;
    }

    public void setC(int c) {
        this.c = c;
    }

    public double square() {

        double p = perimeter()/2.0;

        double s = p * (p - a) * (p - b) * (p - c);

        return Math.sqrt(s);

    }

    public int perimeter() {
        return a + b + c;
    }

}
