package model.statements;

import exceptions.StatementException;
import model.adts.IADTDictionary;
import model.prgstate.PrgState;
import model.types.IType;

public interface IStmt {
    PrgState execute(PrgState state) throws StatementException;

    IADTDictionary<String, IType> typeCheck(IADTDictionary<String, IType> typeEnv) throws StatementException;
}
