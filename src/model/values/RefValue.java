package model.values;

import model.types.IType;
import model.types.RefType;

public class RefValue implements IValue {
    private final int address;
    private final IType locationType;

    public RefValue(int address, IType locationType) { this.address = address; this.locationType = locationType; }

    public int getAddr() { return address; }
    public IType getLocationType() { return locationType; }

    @Override
    public IType getType() { return new RefType(locationType); }

    @Override
    public String toString() {
        return "(" + address + ", " + locationType + ")";
    }

    @Override
    public boolean equals(Object another) {
        if (another instanceof RefValue)
            return getAddr() == ((RefValue)another).getAddr() && getType().equals(((RefValue)another).getType());
        return false;
    }
}
