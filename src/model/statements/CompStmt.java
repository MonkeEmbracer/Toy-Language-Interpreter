package model.statements;

import exceptions.StatementException;
import model.adts.IADTDictionary;
import model.prgstate.PrgState;
import model.types.IType;

public class CompStmt implements IStmt {
    private final IStmt first, second;

    public CompStmt(IStmt first, IStmt second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public PrgState execute(PrgState state) {
        var exeStack = state.getExeStack();
        exeStack.push(second);
        exeStack.push(first);
        return null;
    }

    @Override
    public String toString() {
        return "(" + first.toString() + "; " + second.toString() + ")";
    }

    @Override
    public IADTDictionary<String, IType> typeCheck(IADTDictionary<String, IType> typeEnv) throws StatementException {
        return second.typeCheck(first.typeCheck(typeEnv));
    }
}
