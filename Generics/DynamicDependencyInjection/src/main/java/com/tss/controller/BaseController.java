package com.tss.controller;

import com.tss.config.AppConfig;

public abstract class BaseController {

    protected <T> T get(Class<T> clazz) {
        return AppConfig.create(clazz);
    }
}
