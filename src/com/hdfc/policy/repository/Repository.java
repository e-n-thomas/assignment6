package com.hdfc.policy.repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Generic repository using Map<String, T>.
 */
public class Repository<T> {
    private final Map<String, T> store = new ConcurrentHashMap<>();
    private final IdExtractor<T> idExtractor;

    public Repository(IdExtractor<T> idExtractor) {
        this.idExtractor = idExtractor;
    }

    public void add(T obj) {
        store.put(idExtractor.getId(obj), obj);
    }

    public T getById(String id) {
        return store.get(id);
    }

    public T removeById(String id) {
        return store.remove(id);
    }

    public List<T> listAll() {
        return new ArrayList<>(store.values());
    }

    public Map<String, T> asMap() {
        return Collections.unmodifiableMap(store);
    }

    public interface IdExtractor<T> {
        String getId(T obj);
    }
}
