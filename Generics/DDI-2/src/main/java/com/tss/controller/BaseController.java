package com.tss.controller;

import com.tss.config.ServiceResolver;

public abstract class BaseController {

    protected <T> T resolve(Class<T> type, String name) {
        return ServiceResolver.get(type, name);
    }

    protected <T> T resolveDefault(Class<T> type) {
        return ServiceResolver.getDefault(type);
    }
}
