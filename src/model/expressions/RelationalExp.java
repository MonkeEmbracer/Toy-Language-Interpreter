package model.expressions;

import exceptions.ExpressionException;
import model.adts.IADTDictionary;
import model.adts.IADTHeap;
import model.types.BoolType;
import model.types.IType;
import model.types.IntType;
import model.values.BoolValue;
import model.values.IValue;
import model.values.IntValue;

public class RelationalExp implements IExp {
    private final IExp e1, e2;
    private final String op;

    public RelationalExp(IExp e1, IExp e2, String op) {
        this.e1 = e1;
        this.e2 = e2;
        this.op = op;
    }

    @Override
    public IValue eval(IADTDictionary<String, IValue> symTable, IADTHeap heap) throws ExpressionException {
        IValue v1, v2;
        v1 = e1.eval(symTable, heap);
        v2 = e2.eval(symTable, heap);

        if (v1.getType().equals(new IntType()) && v2.getType().equals(new IntType())) {
            var i1 = (IntValue) v1;
            var i2 = (IntValue) v2;
            int n1 = i1.getVal();
            int n2 = i2.getVal();

            switch (op) {
                case "<": return new BoolValue(n1 < n2);
                case "<=": return new BoolValue(n1 <= n2);
                case ">": return new BoolValue(n1 > n2);
                case ">=": return new BoolValue(n1 >= n2);
                case "==": return new BoolValue(n1 == n2);
                case "!=": return new BoolValue(n1 != n2);
                default: throw new ExpressionException("Invalid arithmetic.");
            }
        }
        else
            throw new ExpressionException("Operands must be integers.");
    }

    @Override
    public String toString() {
        return e1.toString() + " " + op + " " + e2.toString();
    }

    @Override
    public IType typeCheck(IADTDictionary<String, IType> typeEnv) throws ExpressionException {
        IType t1, t2;
        t1 = e1.typeCheck(typeEnv);
        t2 = e2.typeCheck(typeEnv);
        if (t1.equals(new IntType())) {
            if (t2.equals(new IntType()))
                return new BoolType();
            else
                throw new ExpressionException("Second operand is not an integer.");
        }
        else
            throw new ExpressionException("First operand must be an integer.");
    }
}
