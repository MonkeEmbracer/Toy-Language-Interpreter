package model.adts;

import exceptions.ADTException;
import model.values.IValue;

import java.util.Map;
import java.util.Set;

public interface IADTHeap {
    int getFreeValue();

    int add(IValue value);

    IValue get(int address) throws ADTException;

    Set<Integer> keys();

    void update(int address, IValue value) throws ADTException;

    void place(int address, IValue value);

    Map<Integer, IValue> getContents();

    void setContents(Map<Integer, IValue> contents);
}
