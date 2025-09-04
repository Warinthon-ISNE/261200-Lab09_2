package oop.lsp;


public class Lab09_2 {
    public static void main(String[] args) {

        // Creating different bird types
        Sparrow sparrow = new Sparrow();
        Eagle   eagle   = new Eagle();
        Penguin penguin = new Penguin();
        Ostrich ostrich = new Ostrich();


        // move collection
        System.out.println("== All bird moves ==");
        sparrow.move(); // flyable used as move
        eagle.move(); // flyable used as move
        penguin.move();
        ostrich.move();

        // fly collection
        System.out.println("\n== Some bird can fly ==");
        Flyable SparrowFly = new Sparrow();
        Flyable EagleFly = new Eagle();
        SparrowFly.fly();
        EagleFly.fly();


        // fly where moveable is expected || passing moveable in flyable object
        System.out.println("\n== Flyable used as Moveable ==");
        Moveable SparrowAsMoveable = new Sparrow();
        Moveable EagleAsMoveable = new Eagle();
        SparrowAsMoveable.move();
        EagleAsMoveable.move();
    }
        // no bird is force to do something they can't do
        // == won't run/compile ==
        // penguin.fly();
        // ostrich.fly();

        // == this can be the safe subtitution ==
        // Moveable SparrowAsMoveable = new Sparrow();
        // Moveable EagleAsMoveable = new Eagle();
}