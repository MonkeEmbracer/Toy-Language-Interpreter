package model.values;

import model.types.BoolType;
import model.types.IType;

public class BoolValue implements IValue {
    private final boolean val;

    public BoolValue() { val = false; }
    public BoolValue(boolean v) { val = v; }

    public boolean getVal() { return val; }

    @Override
    public IType getType() {
        return new BoolType();
    }

    @Override
    public String toString() {
        return Boolean.toString(val);
    }

    @Override
    public boolean equals(Object another) {
        if (another instanceof BoolValue)
            return getVal() == ((BoolValue)another).getVal();
        return false;
    }
}
