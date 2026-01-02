package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.adts.IADTDictionary;
import model.prgstate.PrgState;
import model.types.IType;
import model.types.RefType;

public class NopStmt implements IStmt {
    @Override
    public PrgState execute(PrgState state) throws StatementException {
        return null;
    }

    @Override
    public String toString() {
        return "Nop";
    }

    @Override
    public IADTDictionary<String, IType> typeCheck(IADTDictionary<String, IType> typeEnv) throws StatementException {
        return typeEnv;
    }
}
