package model.statements;

import exceptions.ExpressionException;
import exceptions.GeneralException;
import exceptions.StatementException;
import model.adts.IADTDictionary;
import model.expressions.IExp;
import model.prgstate.PrgState;
import model.types.IType;

public class AssignStmt implements IStmt {
    private final String id;
    private final IExp exp;

    public AssignStmt(String id, IExp exp) {
        this.id = id;
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws StatementException {
        var symTable = state.getSymTable();
        var heap = state.getHeap();

        try {
            if (symTable.isDefined(id)) {
                var val = exp.eval(symTable, heap);
                var originalVal = symTable.get(id);

                if (val.getType().equals(originalVal.getType())) {
                    symTable.remove(id);
                    symTable.add(id, val);
                }
                else
                    throw new StatementException("Declared type of " + id + " and type of the assigned expression do not match,");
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
            IType typeVar = typeEnv.get(id);
            IType typeExp = exp.typeCheck(typeEnv);
            if (typeVar.equals(typeExp))
                return typeEnv;
            else
                throw new StatementException("Assignment: right hand side and left hand side have different types.");
        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
    }
}
