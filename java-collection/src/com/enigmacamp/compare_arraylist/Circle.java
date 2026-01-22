package com.enigmacamp.compare_arraylist;

import java.util.Objects;

public class Circle {
    private double radius;
    public Circle(double radius) {
        this.radius = radius;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Circle circle = (Circle) obj;
        return Double.compare(circle.radius, radius) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(radius);
    }
}
