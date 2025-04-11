package net.herit.apidemo;

import org.springframework.core.io.support.SpringFactoriesLoader;

import java.util.function.Supplier;

public class RequestResponsBodyMethodProcessorCustomer implements SpringFactoriesLoader.ArgumentResolver {
    @Override
    public <T> T resolve(Class<T> type) {
        return null;
    }

    @Override
    public <T> SpringFactoriesLoader.ArgumentResolver and(Class<T> type, T value) {
        return SpringFactoriesLoader.ArgumentResolver.super.and(type, value);
    }

    @Override
    public <T> SpringFactoriesLoader.ArgumentResolver andSupplied(Class<T> type, Supplier<T> valueSupplier) {
        return SpringFactoriesLoader.ArgumentResolver.super.andSupplied(type, valueSupplier);
    }

    @Override
    public SpringFactoriesLoader.ArgumentResolver and(SpringFactoriesLoader.ArgumentResolver argumentResolver) {
        return SpringFactoriesLoader.ArgumentResolver.super.and(argumentResolver);
    }
}
