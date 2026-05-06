package me.tamvcs.jeorge;

public class FieldTestService {
    @Inject
    private Animal animal;

    public Animal getAnimal() {
        return animal;
    }
}
