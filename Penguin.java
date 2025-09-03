package oop.lsp;

// Penguin can't fly but it can move


public class Penguin implements Moveable{
    @Override
    public void move() {
        System.out.println("Penguin slides on ice.");
    }
}
