package model.adts;

import exceptions.ADTException;

import java.util.LinkedList;
import java.util.List;
import java.util.Iterator;

public class ADTList<T> implements IADTList<T> {
    private final List<T> list;

    public ADTList() {
        list = new LinkedList<>();
    }

    @Override
    public T pop() throws ADTException {
        if (isEmpty())
            throw new ADTException("List is empty.");
        return list.remove(0);
    }

    @Override
    public void add(T val) {
        list.add(val);
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public List<T> getList() {
        return list;
    }

    @Override
    public Iterator<T> iterator() {
        return list.iterator();
    }
}
