package org.enigmacamp.model;

public class Robot {
    private  Position position;
    private Direction direction;

    public Robot(Position position, Direction direction) {
        this.position = position;
        this.direction = direction;
    }

    public void moves(String commands){
        String[] commandArray = commands.split("");
        for (String command : commandArray){
            move(command);
            System.out.println(this);
        }
    }

    private void move(String commandString) {
        try {
            Command command = Command.valueOf(commandString);
            switch (command) {
                case A : forward();
                break;
                case L : direction.turnLeft();
                break;
                case R : direction.turnRight();
                break;
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Command not found");
        }


    }

    private void forward() {

            if(this.direction == Direction.EAST){
                position = position.getRight();
            }
            if(this.direction == Direction.NORTH){
                position = position.getTop();
            }
            if (this.direction == Direction.WEST){
                position = position.getLeft();
            }
            if(this.direction == Direction.SOUTH){
                position = position.getBottom();
            }

    }

    @Override
    public String toString() {
        return "Robot{" +
                "position=" + position +
                ", direction=" + direction +
                '}';
    }
}
