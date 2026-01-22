package com.enigmacamp;

import java.util.Objects;

public class Circle {
    private Integer r;
    private final Double pi = 3.14;

    public Circle(Integer r) {
        this.r = r;
    }

    public Circle() {
    }

    public double getArea() {
        return pi * r * r;
    }

    public double getPerimeter() {
        return 2 * pi * r;
    }
    // getClass
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Circle circle = (Circle) o;
        return Objects.equals(r, circle.r) && Objects.equals(pi, circle.pi);
    }

    @Override
    public int hashCode() {
        return Objects.hash(r, pi);
    }

    //instance of
//    @Override
//    public boolean equals(Object o) {
//        if (!(o instanceof Circle circle)) return false;
//        return Objects.equals(r, circle.r) && Objects.equals(pi, circle.pi);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(r, pi);
//    }

    @Override
    public String toString() {
        return "Circle{" +
                "r=" + r +
                '}';
    }

}
