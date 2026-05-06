package me.tamvcs.jeorge;

import me.tamvcs.jeorge.exception.BindFailedException;
import me.tamvcs.jeorge.provider.InstanceProvider;
import me.tamvcs.jeorge.provider.Provider;
import me.tamvcs.jeorge.provider.TypeInstanceProvider;

import java.util.HashMap;
import java.util.Map;

public abstract class Binder {

    private final Map<Class<?>, Provider<?>> providers = new HashMap<>();

    public abstract void configure();

    public <T> void bind(Class<T> from, Class<? extends T> to) {
        providers.put(from, new TypeInstanceProvider<>(to));
    }

    public void bind(Class<?> from, Object to) {
        if (!from.isInstance(to)) {
            throw new BindFailedException("instance not of type " + from.getName());
        }
        providers.put(from, new InstanceProvider<>(to));
    }

    public Map<Class<?>, Provider<?>> getBindings() {
        providers.clear();
        configure();
        return providers;
    }

}
