package model.expressions;

import exceptions.ExpressionException;
import model.adts.IADTDictionary;
import model.adts.IADTHeap;
import model.types.IType;
import model.values.IValue;

public class VarExp implements IExp {
    String id;

    public VarExp(String id) {
        this.id = id;
    }

    @Override
    public IValue eval(IADTDictionary<String, IValue> symTable, IADTHeap heap) throws ExpressionException {
        return symTable.get(id);
    }

    @Override
    public String toString() {
        return id;
    }

    @Override
    public IType typeCheck(IADTDictionary<String, IType> typeEnv) throws ExpressionException {
        return typeEnv.get(id);
    }
}
