package org.project.common.repository;

public interface CsvMapper<T> {
    String header();
    String toLine(T item);
    T fromLine(String Line);
}
