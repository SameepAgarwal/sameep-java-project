package org.project.common;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class Repository<T> {
    private final Map<String, T> items = new LinkedHashMap<>();

    public void add(String id, T item){
        items.put(id, item);
    }

    public T findById(String id){
        return items.get(id);
    }

    public void remove(String id){
        items.remove(id);
    }

    public Collection<T> getAll(){
        return items.values();
    }

    public boolean contains(String id){
        return items.containsKey(id);
    }
}
