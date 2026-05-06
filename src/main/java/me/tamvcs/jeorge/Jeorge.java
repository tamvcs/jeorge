package me.tamvcs.jeorge;

import me.tamvcs.jeorge.internal.InternalInjectorBuilder;

import java.util.Arrays;

public interface Jeorge {

    static Injector createInjector(Binder... binders) {
        return createInjector(Arrays.asList(binders));
    }

    static Injector createInjector(Iterable<? extends Binder> binders) {
        return new InternalInjectorBuilder().binders(binders).build();
    }

}
