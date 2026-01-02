package model.expressions;

import exceptions.ExpressionException;
import model.adts.IADTDictionary;
import model.adts.IADTHeap;
import model.types.IType;
import model.values.IValue;

public interface IExp {
    IValue eval(IADTDictionary<String, IValue> symTable, IADTHeap heap) throws ExpressionException;

    IType typeCheck(IADTDictionary<String, IType> typeEnv) throws ExpressionException;
}
