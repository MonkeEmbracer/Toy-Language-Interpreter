package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.adts.ADTStack;
import model.adts.IADTDictionary;
import model.prgstate.PrgState;
import model.types.BoolType;
import model.types.IType;

public class ForkStmt implements IStmt {
    private final IStmt stmt;

    public ForkStmt(IStmt stmt) {
        this.stmt = stmt;
    }

    @Override
    public PrgState execute(PrgState state) throws StatementException {
        var exeStack = new ADTStack<IStmt>();
        var symTable = state.getSymTable().deepCopy();
        var out = state.getOut();
        var fileTable = state.getFileTable();
        var heap = state.getHeap();
        return new PrgState(exeStack, symTable, out, fileTable, heap, stmt);
    }

    @Override
    public String toString() {
        return "fork(" + stmt + ")";
    }

    @Override
    public IADTDictionary<String, IType> typeCheck(IADTDictionary<String, IType> typeEnv) throws StatementException {
        stmt.typeCheck(typeEnv.deepCopy());
        return typeEnv;
    }
}
