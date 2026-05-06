package me.tamvcs.jeorge;

public class TestBinder extends Binder {
    @Override
    public void configure() {
        bind(Animal.class, Cat.class);
    }
}
