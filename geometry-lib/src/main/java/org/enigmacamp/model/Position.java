package org.enigmacamp.model;

import java.util.Objects;

public class Position {
    private Integer coordinateX;
    private Integer coordinateY;

    public Position(Integer coordinateX, Integer coordinateY) {
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
    }

    public Position getRight() {
        return new Position(this.coordinateX+1, coordinateY);
    }

    public Position getLeft(){
        return new Position(this.coordinateX-1, coordinateY);
    }

    public Position getTop() {
        return new Position(this.coordinateX, coordinateY+1);
    }

    public Position getBottom() {
        return new Position(this.coordinateX, coordinateY-1);
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Position position = (Position) object;
        return Objects.equals(coordinateX, position.coordinateX) && Objects.equals(coordinateY, position.coordinateY);
    }

    @Override
    public int hashCode() {
        return Objects.hash(coordinateX, coordinateY);
    }

    @Override
    public String toString() {
        return "Position{" +
                "coordinateX=" + coordinateX +
                ", coordinateY=" + coordinateY +
                '}';
    }
}
