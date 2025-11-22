package com.example.genericmvc.controller;

import com.example.genericmvc.service.BaseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class BaseController<T, ID> {

    protected final BaseService<T, ID> service;

    public BaseController(BaseService<T, ID> service) {
        this.service = service;
    }

    @PostMapping
    public T save(@RequestBody T entity) {
        return service.save(entity);
    }

    @GetMapping("/{id}")
    public T get(@PathVariable ID id) {
        return service.getById(id);
    }

    @GetMapping
    public List<T> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public T update(@PathVariable ID id, @RequestBody T entity) {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable ID id) {
        service.delete(id);
        return "Deleted Successfully";
    }
}
