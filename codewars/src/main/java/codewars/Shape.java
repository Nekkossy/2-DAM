package codewars;

abstract class Shape implements Comparable<Shape> {

    public abstract double getArea();

    @Override
    public int compareTo(Shape otra) {
        return Double.compare(this.getArea(), otra.getArea());
    }
}

class Square extends Shape {
    double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double getArea() {
        return side * side;
    }
}

class Rectangle extends Shape {
    double width;
    double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }
}

class Triangle extends Shape {
    double base;
    double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return base * height / 2;
    }
}

class Circle extends Shape {
    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return radius * radius * Math.PI;
    }
}

class CustomShape extends Shape {
    double area;

    public CustomShape(double area) {
        this.area = area;
    }

    @Override
    public double getArea() {
        return area;
    }
}
