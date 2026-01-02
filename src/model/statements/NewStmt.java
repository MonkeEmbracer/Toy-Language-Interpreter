package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.adts.IADTDictionary;
import model.expressions.IExp;
import model.prgstate.PrgState;
import model.types.BoolType;
import model.types.IType;
import model.types.RefType;
import model.values.RefValue;

public class NewStmt implements IStmt {
    private final String id;
    private final IExp exp;

    public NewStmt(String id, IExp exp) {
        this.id = id;
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws StatementException {
        try {
            var symTable = state.getSymTable();
            var heap = state.getHeap();

            if (!symTable.isDefined(id))
                throw new StatementException("Variable " + id + " is undefined.");

            var val = symTable.get(id);
            if (!(val.getType() instanceof RefType))
                throw new StatementException("Variable " + id + " is not a reference type.");

            var ref = (RefValue) val;
            var eval = exp.eval(symTable, heap);
            if (!eval.getType().equals(ref.getLocationType()))
                throw new StatementException("Variable types do not match.");

            var address = heap.add(eval);
            symTable.add(id, new RefValue(address, ref.getLocationType()));
        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
        return null;
    }

    @Override
    public String toString() {
        return "new(" + id + ", " + exp.toString() + ")";
    }

    @Override
    public IADTDictionary<String, IType> typeCheck(IADTDictionary<String, IType> typeEnv) throws StatementException {
        try {
            IType typeVar = typeEnv.get(id);
            IType typeExp = exp.typeCheck(typeEnv);
            if (typeVar.equals(new RefType(typeExp)))
                return typeEnv;
            else
                throw new StatementException("NEW statement: right hand side and left hand side have different types.");
        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
    }
}
