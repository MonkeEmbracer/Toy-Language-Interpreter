package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.adts.IADTDictionary;
import model.expressions.IExp;
import model.prgstate.PrgState;
import model.types.IType;

public class PrintStmt implements IStmt {
    private final IExp exp;

    public PrintStmt(IExp exp) {
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws StatementException {
        var out = state.getOut();
        try {
            out.add(exp.eval(state.getSymTable(), state.getHeap()));
        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
        return null;
    }

    @Override
    public String toString() {
        return "print(" + exp.toString() + ")";
    }

    @Override
    public IADTDictionary<String, IType> typeCheck(IADTDictionary<String, IType> typeEnv) throws StatementException {
        try {
            exp.typeCheck(typeEnv);
            return typeEnv;
        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
    }
}
