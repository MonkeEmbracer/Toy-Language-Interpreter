package model.expressions;

import exceptions.ExpressionException;
import model.adts.IADTDictionary;
import model.adts.IADTHeap;
import model.types.BoolType;
import model.types.IType;
import model.types.IntType;
import model.values.IValue;
import model.values.BoolValue;

public class LogicExp implements IExp {
    private final IExp e1, e2;
    private final char op;

    public LogicExp(IExp e1, IExp e2, char op) {
        this.e1 = e1;
        this.e2 = e2;
        this.op = op;
    }

    @Override
    public IValue eval(IADTDictionary<String, IValue> symTable, IADTHeap heap) throws ExpressionException {
        IValue v1, v2;
        v1 = e1.eval(symTable, heap);
        v2 = e2.eval(symTable, heap);

        if (v1.getType().equals(new BoolType()) && v2.getType().equals(new BoolType())) {
            var i1 = (BoolValue) v1;
            var i2 = (BoolValue) v2;
            boolean n1 = i1.getVal();
            boolean n2 = i2.getVal();

            switch (op) {
                case '&': return new BoolValue(n1 && n2);
                case '|': return new BoolValue(n1 || n2);
                default: throw new ExpressionException("Invalid arithmetic.");
            }
        }
        else
            throw new ExpressionException("Operands must be booleans.");
    }

    @Override
    public String toString() {
        return e1.toString() + " " + op + op + " " + e2.toString();
    }

    @Override
    public IType typeCheck(IADTDictionary<String, IType> typeEnv) throws ExpressionException {
        IType t1, t2;
        t1 = e1.typeCheck(typeEnv);
        t2 = e2.typeCheck(typeEnv);
        if (t1.equals(new BoolType())) {
            if (t2.equals(new BoolType()))
                return new BoolType();
            else
                throw new ExpressionException("Second operand is not an integer.");
        }
        else
            throw new ExpressionException("First operand must be an integer.");
    }
}
