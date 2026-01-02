package model.expressions;

import exceptions.ExpressionException;
import model.adts.IADTDictionary;
import model.adts.IADTHeap;
import model.types.IType;
import model.values.IValue;

public class ValueExp implements IExp {
    IValue val;

    public ValueExp(IValue val) {
        this.val = val;
    }

    @Override
    public IValue eval(IADTDictionary<String, IValue> symTable, IADTHeap heap) throws ExpressionException {
        return val;
    }

    @Override
    public String toString() {
        return val.toString();
    }

    @Override
    public IType typeCheck(IADTDictionary<String, IType> typeEnv) throws ExpressionException {
        return val.getType();
    }
}
