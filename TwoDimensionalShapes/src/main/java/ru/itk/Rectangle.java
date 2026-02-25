package ru.itk;

public class Rectangle {

    private int a;
    private int b;

    public Rectangle(int a, int b) {

        this.a = a;
        this.b = b;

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

    public int square() {
        return a * b;
    }

    public int perimeter() {
        return a * 2 + b * 2;
    }

}
