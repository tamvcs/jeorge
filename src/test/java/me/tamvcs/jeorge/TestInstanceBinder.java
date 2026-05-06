package me.tamvcs.jeorge;

public class TestInstanceBinder extends Binder {
    @Override
    public void configure() {
        bind(Animal.class, new Cat());
    }
}
