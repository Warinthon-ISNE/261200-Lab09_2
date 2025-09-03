package oop.lsp;

// Sparrow is flyable which count as moving


public class Sparrow implements Flyable{
    @Override
    public void move() {
        System.out.println("Sparrow hops on tree branch.");
    }

    @Override
    public void fly() {
        System.out.println("Sparrow fly crazily.");
    }
}
