package model.values;

import model.types.IType;
import model.types.StringType;

public class StringValue implements IValue {
    private final String val;

    public StringValue() { val = ""; }
    public StringValue(String v) { val = v; }

    public String getVal() { return val; }

    @Override
    public IType getType() {
        return new StringType();
    }

    @Override
    public String toString() {
        return "\"" + val + "\"";
    }

    @Override
    public boolean equals(Object another) {
        if (another instanceof StringValue)
            return getVal().equals(((StringValue)another).getVal());
        return false;
    }
}
