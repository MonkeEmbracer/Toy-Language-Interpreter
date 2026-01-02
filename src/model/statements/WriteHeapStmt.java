package model.statements;

import exceptions.ADTException;
import exceptions.ExpressionException;
import exceptions.StatementException;
import model.adts.IADTDictionary;
import model.expressions.IExp;
import model.prgstate.PrgState;
import model.types.IType;
import model.types.RefType;
import model.types.StringType;
import model.values.RefValue;

public class WriteHeapStmt implements IStmt {
    private final String id;
    private final IExp exp;

    public WriteHeapStmt(String id, IExp exp) {
        this.id = id;
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws StatementException {
        var symTable = state.getSymTable();
        var heap = state.getHeap();

        try {
            if (symTable.isDefined(id)) {
                var val = symTable.get(id);
                if (!(val instanceof RefValue))
                    throw new StatementException("Variable must be of type Reference.");

                var ref = (RefValue) val;
                var newVal = exp.eval(symTable, heap);
                if (!ref.getLocationType().equals(newVal.getType()))
                    throw new StatementException("Variable types must match.");

                try {
                    heap.update(ref.getAddr(), newVal);
                } catch (ADTException _) {
                    throw new StatementException("Heap write error.");
                }
            }
            else
                throw new StatementException("Variable " + id + " is undefined.");
        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
        return null;
    }

    @Override
    public String toString() {
        return id + " = " + exp.toString();
    }

    @Override
    public IADTDictionary<String, IType> typeCheck(IADTDictionary<String, IType> typeEnv) throws StatementException {
        try {
            if (typeEnv.get(id).equals(new RefType(exp.typeCheck(typeEnv))))
                return typeEnv;
            else
                throw new StatementException("Write Heap Error: Variable and expression types are incompatible.");
        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
    }
}
