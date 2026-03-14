package org.example;

import  java.util.*;

public class DataStore<T> {
    private List<T> dataCollection = new ArrayList<>();

    public void add(T item){
        dataCollection.add(item);
    }

    public List<T> getAll() {
        return dataCollection;
    }
}
