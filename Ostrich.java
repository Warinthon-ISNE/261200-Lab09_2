package oop.lsp;

// Ostrich can't fly but it can move


public class Ostrich implements Moveable{
    @Override
    public void move() {
        System.out.println("Ostrich runs across the land.");
    }
}
