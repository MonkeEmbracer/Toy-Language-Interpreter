package model.types;

import model.values.IValue;
import model.values.RefValue;

public class RefType implements IType {
    IType inner;

    public RefType(IType inner) { this.inner = inner; }

    public IType getInner() { return inner; }

    @Override
    public boolean equals(Object another) {
        if (another instanceof RefType)
            return inner.equals(((RefType) another).getInner());
        return false;
    }

    @Override
    public IValue getDefault() {
        return new RefValue(0, inner);
    }

    @Override
    public String toString() {
        return "ref " + inner.toString();
    }
}
