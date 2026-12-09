public class Main {
    public static void main(String[] args){
        MovablePoint box = new MovablePoint(0, 0, 5, 5);

        System.out.println("======TEST=====");
        System.out.println("Box's point stop before move is: X = " + box.getX()
                            + " , Y = " + box.getY());
        box.moveUp();
        System.out.println("After moving up: X = " + box.getX()
                            + " Y = " + box.getY());

        box.moveLeft();
        System.out.println("and moving left: X = " + box.getX()
                + " Y = " + box.getY());

        box.moveDown();
        System.out.println("and moving down: X = " + box.getX()
                + " Y = " + box.getY());

        box.moveRight();
        System.out.println("finally moving right to return to start point: X = " + box.getX()
                + " Y = " + box.getY());
    }
}
