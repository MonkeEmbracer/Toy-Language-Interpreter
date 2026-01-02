package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.adts.IADTDictionary;
import model.expressions.IExp;
import model.prgstate.PrgState;
import model.types.IType;
import model.types.RefType;
import model.types.StringType;
import model.values.StringValue;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CloseRFile implements IStmt {
    private final IExp exp;

    public CloseRFile(IExp exp) {
        this.exp = exp;
    }

    @Override
    public PrgState execute(PrgState state) throws StatementException {
        try {
            var symTable = state.getSymTable();
            var heap = state.getHeap();
            var val = exp.eval(symTable, heap);

            if (!val.getType().equals(new StringType()))
                throw new StatementException("File name must be of type string.");

            var fileName = (StringValue) val;
            var fileTable = state.getFileTable();

            if (!fileTable.isDefined(fileName))
                throw new StatementException("File is not opened.");

            var fileDesc = fileTable.get(fileName);
            fileDesc.close();
            fileTable.remove(fileName);

        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
        catch (IOException e) {
            throw new StatementException("Could not open file.");
        }
        return null;
    }

    @Override
    public String toString() {
        return "closeRFile(" + exp + ")";
    }

    @Override
    public IADTDictionary<String, IType> typeCheck(IADTDictionary<String, IType> typeEnv) throws StatementException {
        try {
            if (exp.typeCheck(typeEnv).equals(new StringType()))
                return typeEnv;
            else
                throw new StatementException("File name must be of type string.");
        } catch (ExpressionException e) {
            throw new StatementException(e.getMessage());
        }
    }
}
