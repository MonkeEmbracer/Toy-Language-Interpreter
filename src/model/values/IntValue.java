package model.values;

import model.types.IType;
import model.types.IntType;

public class IntValue implements IValue {
    private final int val;

    public IntValue() { val = 0; }
    public IntValue(int v) { val = v; }

    public int getVal() { return val; }

    @Override
    public IType getType() {
        return new IntType();
    }

    @Override
    public String toString() {
        return Integer.toString(val);
    }

    @Override
    public boolean equals(Object another) {
        if (another instanceof IntValue)
            return getVal() == ((IntValue)another).getVal();
        return false;
    }
}
