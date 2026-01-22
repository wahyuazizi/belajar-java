package org.enigmacamp;

import org.enigmacamp.model.Direction;
import org.enigmacamp.model.Position;
import org.enigmacamp.model.Robot;

public class Main {
    public static void main(String[] args) {

        Position initialPosition = new Position(0, 0);
        Direction direction = Direction.NORTH;

        Robot robot = new Robot(initialPosition, direction);

        robot.moves("AARALA");
    }

}