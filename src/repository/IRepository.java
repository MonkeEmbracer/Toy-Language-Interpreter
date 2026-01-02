package repository;

import exceptions.GeneralException;
import model.prgstate.PrgState;

import java.util.List;

public interface IRepository {
    void addProgram(PrgState prg);

    void logPrgStateExec(PrgState prg) throws GeneralException;

    List<PrgState> getPrgList();

    void setPrgList(List<PrgState> prgList);
}
