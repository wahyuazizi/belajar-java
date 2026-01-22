package org.enigmacamp.model;

public enum Direction {
    NORTH,
    EAST,
    SOUTH,
    WEST;

    public Direction tes(){
        return Direction.values()[this.ordinal()];
    }

    public Direction turnRight(){
        int newDirection = (this.ordinal() + 1)%4;
        return Direction.values()[newDirection];
    }

    public Direction turnLeft(){
        int newDirection = (this.ordinal() +3)%4;
        return Direction.values()[newDirection];
    }
}
