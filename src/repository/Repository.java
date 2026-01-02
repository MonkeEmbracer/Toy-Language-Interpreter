package repository;

import exceptions.GeneralException;
import model.prgstate.PrgState;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Repository implements IRepository {
    private List<PrgState> programs;
    private final String logFilePath;

    public Repository() {
        programs = new ArrayList<>();
        logFilePath = "./log.txt";
    }

    public Repository(String logFilePath) {
        programs = new ArrayList<>();
        this.logFilePath = logFilePath;
    }

    @Override
    public void addProgram(PrgState prg) {
        programs.add(prg);
    }

    @Override
    public void logPrgStateExec(PrgState prg) throws GeneralException {
        try {
            var logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)));
            logFile.print(prg.logString());
            logFile.close();
        } catch (IOException e) {
            throw new GeneralException("Error writing to log file.");
        }
    }

    @Override
    public List<PrgState> getPrgList() {
        return programs;
    }

    @Override
    public void setPrgList(List<PrgState> prgList) {
        programs = prgList;
    }
}
