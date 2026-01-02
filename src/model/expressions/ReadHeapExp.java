package model.expressions;

import exceptions.ADTException;
import exceptions.ExpressionException;
import model.adts.IADTDictionary;
import model.adts.IADTHeap;
import model.types.IType;
import model.types.IntType;
import model.types.RefType;
import model.values.IValue;
import model.values.RefValue;

public class ReadHeapExp implements IExp {
    IExp exp;

    public ReadHeapExp(IExp exp) { this.exp = exp; }

    @Override
    public IValue eval(IADTDictionary<String, IValue> symTable, IADTHeap heap) throws ExpressionException {
        var eval = exp.eval(symTable, heap);
        if (!(eval instanceof RefValue))
            throw new ExpressionException("Value is not of type Reference.");

        var ref = (RefValue) eval;
        var address = ref.getAddr();
        try {
            return heap.get(address);
        } catch (ADTException e) {
            throw new ExpressionException(e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "rH(" + exp + ")";
    }

    @Override
    public IType typeCheck(IADTDictionary<String, IType> typeEnv) throws ExpressionException {
        IType t = exp.typeCheck(typeEnv);
        if (t instanceof RefType) {
            RefType ref = (RefType) t;
            return ref.getInner();
        }
        else
            throw new ExpressionException("The rH argument is not a Ref Type.");
    }
}
