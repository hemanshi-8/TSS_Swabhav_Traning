package com.tss.config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class AppConfig implements ApplicationContextAware {

    private static ApplicationContext context;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        context = applicationContext;
    }

    public static <T> T create(Class<T> clazz) {
    try {
        return context.getBean(clazz);  // Case 1: Bean exists
    } catch (Exception e) {

        // Case 2: If clazz is an interface → find its implementation
        String[] beanNames = context.getBeanNamesForType(clazz);
        if (beanNames.length > 0) {
            return (T) context.getBean(beanNames[0]);  // Return the impl
        }

        // Case 3: If no bean → manual instance
        try {
            return clazz.getDeclaredConstructor().newInstance();
        } catch (Exception ex) {
            throw new RuntimeException("Cannot create instance for: " + clazz.getName(), ex);
        }
    }
}
}
