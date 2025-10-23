package com.directi.training.lsp.exercise;

public class Pool {
    public void run() {
        Quackable donaldDuck = new Duck();
        Quackable electricDuck = new ElectronicDuck();
        
        ((ElectronicDuck) electricDuck).turnOn(); 

        quack(donaldDuck, electricDuck);
        swim((Swimmable) donaldDuck, (Swimmable) electricDuck);
    }

    private void quack(Quackable... ducks) {
        for (Quackable duck : ducks) duck.quack();
    }

    private void swim(Swimmable... ducks) {
        for (Swimmable duck : ducks) duck.swim();
    }

    public static void main(String[] args) {
        new Pool().run();
    }
}
