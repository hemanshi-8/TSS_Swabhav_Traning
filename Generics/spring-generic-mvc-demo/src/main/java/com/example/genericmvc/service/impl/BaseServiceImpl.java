package com.example.genericmvc.service.impl;

import com.example.genericmvc.exception.ResourceNotFoundException;
import com.example.genericmvc.repository.BaseRepository;
import com.example.genericmvc.service.BaseService;

import java.util.List;

public class BaseServiceImpl<T, ID> implements BaseService<T, ID> {

    protected final BaseRepository<T, ID> repository;

    public BaseServiceImpl(BaseRepository<T, ID> repository) {
        this.repository = repository;
    }

    @Override
    public T save(T entity) {
        return repository.save(entity);
    }

    @Override
    public T update(ID id, T entity) {
        if (!repository.existsById(id))
            throw new ResourceNotFoundException("ID Not Found: " + id);

        return repository.save(entity);
    }

    @Override
    public void delete(ID id) {
        if (!repository.existsById(id))
            throw new ResourceNotFoundException("ID Not Found: " + id);

        repository.deleteById(id);
    }

    @Override
    public T getById(ID id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ID Not Found: " + id));
    }

    @Override
    public List<T> getAll() {
        return repository.findAll();
    }
}
