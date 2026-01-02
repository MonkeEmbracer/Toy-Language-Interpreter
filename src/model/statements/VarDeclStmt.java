package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.adts.IADTDictionary;
import model.prgstate.PrgState;
import model.types.IType;

public class VarDeclStmt implements IStmt {
    private final String id;
    private final IType type;

    public VarDeclStmt(String id, IType type) {
        this.id = id;
        this.type = type;
    }

    @Override
    public PrgState execute(PrgState state) throws StatementException {
        var symTable = state.getSymTable();

        if (symTable.isDefined(id))
            throw new StatementException("Variable " + id + " is already defined.");

        symTable.add(id, type.getDefault());

        return null;
    }

    @Override
    public String toString() {
        return type.toString() + " " + id;
    }

    @Override
    public IADTDictionary<String, IType> typeCheck(IADTDictionary<String, IType> typeEnv) throws StatementException {
        typeEnv.add(id, type);
        return typeEnv;
    }
}
