package com.tss.config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ServiceResolver implements ApplicationContextAware {

    private static ApplicationContext context;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        context = applicationContext;
    }

    // Get implementation by name
    public static <T> T get(Class<T> type, String name) {
        return context.getBean(name, type);
    }

    // Get all implementations
    public static <T> Map<String, T> getAll(Class<T> type) {
        return context.getBeansOfType(type);
    }

    // Get single implementation (throws if multiple)
    public static <T> T getDefault(Class<T> type) {
        Map<String, T> map = context.getBeansOfType(type);
        if (map.size() == 1) {
            return map.values().iterator().next();
        }
        throw new RuntimeException("Multiple implementations found. Specify name explicitly.");
    }
}


