package org.project.common.repository;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public interface Repository<T, ID> {
    void add(T item);
    T findById(ID id);
    boolean remove(ID id);
    Collection<T> getAll();
    boolean contains(ID id);
}
