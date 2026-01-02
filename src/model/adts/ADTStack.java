package model.adts;

import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

import exceptions.ADTException;

public class ADTStack<T> implements IADTStack<T> {
    private final Deque<T> deque;

    public ADTStack() {
        deque = new LinkedList<>();
    }

    @Override
    public T pop() throws ADTException {
        if (isEmpty()) {
            throw new ADTException("Stack is empty.");
        }
        return deque.pop();
    }

    @Override
    public T top() throws ADTException {
        if (isEmpty()) {
            throw new ADTException("Stack is empty.");
        }
        return deque.peek();
    }

    @Override
    public void push(T val) {
        deque.push(val);
    }

    @Override
    public boolean isEmpty() {
        return deque.isEmpty();
    }

    @Override
    public Deque<T> getStack() {
        return deque;
    }

    @Override
    public Iterator<T> iterator() {
        return deque.iterator();
    }
}
