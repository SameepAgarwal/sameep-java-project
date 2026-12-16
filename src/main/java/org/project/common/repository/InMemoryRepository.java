package org.project.common.repository;

import org.project.common.Identifiable;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class InMemoryRepository<T extends Identifiable<ID>, ID> implements Repository<T,ID> {

    private final Map<ID, T> items = new LinkedHashMap<>();

    @Override
    public void add(T item){
        items.put(item.getId(), item);
    }

    @Override
    public T findById(ID id){
        return items.get(id);
    }

    @Override
    public boolean remove(ID id){
        return items.remove(id) != null;
    }

    @Override
    public Collection<T> getAll(){
        return items.values();
    }

    @Override
    public boolean contains(ID id){
        return items.containsKey(id);
    }
}
