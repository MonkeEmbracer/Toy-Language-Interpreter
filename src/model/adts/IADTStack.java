package model.adts;

import java.util.Deque;

import exceptions.ADTException;

public interface IADTStack<T> extends Iterable<T> {
    T pop() throws ADTException;

    T top() throws ADTException;

    void push(T val);

    boolean isEmpty();

    Deque<T> getStack();


}
