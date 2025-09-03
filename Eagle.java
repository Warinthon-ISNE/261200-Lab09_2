package oop.lsp;

// Eagle is flyable which count as moving


public class Eagle implements Flyable{
    @Override
    public void move() {
        System.out.println("Eagle hops American billboard.");
    }

    @Override
    public void fly() {
        System.out.println("Eagle fly freely.");
    }
}
