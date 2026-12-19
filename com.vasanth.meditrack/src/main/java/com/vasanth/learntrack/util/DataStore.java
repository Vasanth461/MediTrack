package com.vasanth.learntrack.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class DataStore<T> {

    private final Map<Integer, T> storage = new HashMap<>();
    private final Function<T, Integer> idExtractor;

    public DataStore(Function<T, Integer> idExtractor) {
        this.idExtractor = idExtractor;
    }

    public void save(T entity) {
        int id = idExtractor.apply(entity);
        storage.put(id, entity);
    }

    public Optional<T> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    public boolean deleteById(int id) {
        return storage.remove(id) != null;
    }

    public boolean existsById(int id) {
        return storage.containsKey(id);
    }

    public int size() {
        return storage.size();
    }
}
