package model.adts;

import exceptions.ADTException;
import model.values.IValue;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ADTHeap implements IADTHeap {
    private Integer freeValue;
    private Map<Integer, IValue> map;

    public ADTHeap() {
        freeValue = 1;
        map = new HashMap<>();
    }

    private Integer nextFreeValue() {
        do
            freeValue += 1;
        while (map.containsKey(freeValue));
        return freeValue;
    }

    @Override
    public int getFreeValue() {
        return freeValue;
    }

    @Override
    public int add(IValue value) {
        map.put(freeValue, value);
        var oldValue = freeValue;
        freeValue = nextFreeValue();
        return oldValue;
    }

    @Override
    public IValue get(int address) throws ADTException {
        if (!map.containsKey(address))
            throw new ADTException("Variable does not exist in the heap memory.");
        return map.get(address);
    }

    @Override
    public Set<Integer> keys() {
        return map.keySet();
    }

    @Override
    public void update(int address, IValue value) throws ADTException {
        if (!map.containsKey(address))
            throw new ADTException("Variable does not exist in the heap memory.");
        map.put(address, value);
    }

    @Override
    public void place(int address, IValue value) {
        map.put(address, value);
    }

    @Override
    public Map<Integer, IValue> getContents() {
        return map;
    }

    @Override
    public void setContents(Map<Integer, IValue> contents) {
        map = contents;
    }
}
