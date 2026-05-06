package me.tamvcs.jeorge;

public class StaticFieldTestService {

    @Inject
    private static Animal injectedFieldAnimal;

    public static Animal getInjectedFieldAnimal() {
        return injectedFieldAnimal;
    }

}
