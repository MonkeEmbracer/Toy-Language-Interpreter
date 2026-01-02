package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.adts.IADTDictionary;
import model.expressions.IExp;
import model.prgstate.PrgState;
import model.types.IType;
import model.types.IntType;
import model.types.StringType;
import model.values.IntValue;
import model.values.StringValue;

import java.io.IOException;

public class ReadFile implements IStmt {
    private final IExp exp;
    private final String varName;

    public ReadFile(IExp exp, String varName) {
        this.exp = exp;
        this.varName = varName;
    }

    @Override
    public PrgState execute(PrgState state) throws StatementException {
        try {
            var symTable = state.getSymTable();
            var heap = state.getHeap();
            var val = exp.eval(symTable, heap);

            if (!val.getType().equals(new StringType()))
                throw new StatementException("File name must be of type string.");

            if (!symTable.isDefined(varName))
                throw new StatementException("Variable " + varName + " not found.");

            if (!symTable.get(varName).getType().equals(new IntType()))
                throw new StatementException("Variable must be of type int.");

            var fileName = (StringValue) val;
            var fileTable = state.getFileTable();
            var fileDesc = fileTable.get(fileName);

            if (fileDesc == null)
                throw new StatementException("File not found.");

            var line = fileDesc.readLine();
            int value = 0;
            if (line != null)
                value = Integer.parseInt(line);

            symTable.update(varName, new IntValue(value));

        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
        catch (IOException e) {
            throw new StatementException("Error reading file.");
        }
        return null;
    }

    @Override
    public String toString() {
        return "readFile(" + exp + ", " + varName + ")";
    }

    @Override
    public IADTDictionary<String, IType> typeCheck(IADTDictionary<String, IType> typeEnv) throws StatementException {
        try {
            if (exp.typeCheck(typeEnv).equals(new StringType())) {
                if (typeEnv.get(varName).equals(new IntType()))
                    return typeEnv;
                else
                    throw new StatementException("Variable must be of type int.");
            }
            else
                throw new StatementException("File name must be of type string.");
        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
    }
}
