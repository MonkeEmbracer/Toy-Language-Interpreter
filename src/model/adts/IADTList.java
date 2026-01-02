package model.adts;

import exceptions.ADTException;

import java.util.List;

public interface IADTList<T> extends Iterable<T> {
    T pop() throws ADTException;

    void add(T val);

    boolean isEmpty();

    List<T> getList();
}
