package model.statements;

import exceptions.ExpressionException;
import exceptions.StatementException;
import model.adts.IADTDictionary;
import model.expressions.IExp;
import model.prgstate.PrgState;
import model.types.IType;
import model.types.StringType;
import model.values.StringValue;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class OpenRFile implements IStmt {
    private final IExp exp;

    public OpenRFile(IExp exp) {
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

            if (fileTable.isDefined(fileName))
                throw new StatementException("File name already in use.");

            var fileDesc = new BufferedReader(new FileReader(fileName.getVal()));
            fileTable.add(fileName, fileDesc);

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
        return "openRFile(" + exp + ")";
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
