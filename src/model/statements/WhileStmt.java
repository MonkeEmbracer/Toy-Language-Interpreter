package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.adts.IADTDictionary;
import model.expressions.IExp;
import model.prgstate.PrgState;
import model.types.BoolType;
import model.types.IType;
import model.values.BoolValue;

public class WhileStmt implements IStmt {
    private final IExp exp;
    private final IStmt stmt;

    public WhileStmt(IExp exp, IStmt stmt) {
        this.exp = exp;
        this.stmt = stmt;
    }

    @Override
    public PrgState execute(PrgState state) throws StatementException {
        try {
            var val = exp.eval(state.getSymTable(), state.getHeap());

            if (val.getType().equals(new BoolType())) {
                var exeStack = state.getExeStack();
                var condition = (BoolValue) val;

                if (condition.getVal()) {
                    exeStack.push(this);
                    exeStack.push(stmt);
                }
            }
            else
                throw new StatementException("Condition is not boolean.");
            return null;
        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "while (" + exp.toString() + ") do " + stmt.toString();
    }

    @Override
    public IADTDictionary<String, IType> typeCheck(IADTDictionary<String, IType> typeEnv) throws StatementException {
        try {
            IType typeExp = exp.typeCheck(typeEnv);
            if (typeExp.equals(new BoolType())) {
                stmt.typeCheck(typeEnv.deepCopy());
                return typeEnv;
            }
            else
                throw new StatementException("Condition for WHILE is not boolean.");
        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
    }
}
