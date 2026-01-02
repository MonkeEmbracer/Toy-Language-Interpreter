package controller;

import exceptions.ADTException;
import exceptions.GeneralException;
import model.adts.ADTHeap;
import model.adts.IADTDictionary;
import model.adts.IADTHeap;
import model.adts.IADTList;
import model.prgstate.PrgState;
import model.statements.IStmt;
import model.values.IValue;
import model.values.RefValue;
import model.values.StringValue;
import repository.IRepository;
import repository.Repository;

import java.io.BufferedReader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class Controller {
    private final IRepository repo;
    private final boolean displayFlag;
    private ExecutorService executor;

    public Controller() {
        repo = new Repository();
        displayFlag = true;
    }

    public Controller(boolean displayFlag) {
        repo = new Repository();
        this.displayFlag = displayFlag;
    }

    public Controller(IRepository repo) {
        this.repo = repo;
        displayFlag = true;
    }

    public Controller(IRepository repo, boolean displayFlag) {
        this.repo = repo;
        this.displayFlag = displayFlag;
    }

    /*public PrgState executeOneStep(PrgState state) throws GeneralException {
        var exeStack = state.getExeStack();
        if (exeStack.isEmpty())
            throw new GeneralException("Program execution stack is empty.");

        var stmt = exeStack.pop();
        var ret = stmt.execute(state);

        if (displayFlag)
            displayCurrentState(state);
        return ret;
    }*/

    public void oneStepForAllPrgs(List<PrgState> prgList) throws InterruptedException {
        /*prgList.forEach(prg -> {
            try {
                repo.logPrgStateExec(prg);
            } catch (GeneralException e) {
                System.out.println(e.getMessage());
            }
        });*/

        List<Callable<PrgState>> callList = prgList.stream()
                .map(p -> (Callable<PrgState>) (p::oneStep))
                .collect(Collectors.toList());

        List<PrgState> newPrgList = executor.invokeAll(callList).stream()
                .map(future -> { try { return future.get(); }
                    catch (Exception e) { System.out.println(e.getMessage()); return null; }})
                .filter (p -> p != null)
                .collect(Collectors.toList());

        prgList.addAll(newPrgList);


        prgList.forEach(prg -> {
            try {
                repo.logPrgStateExec(prg);
                if (displayFlag)
                    displayCurrentState(prg);
            } catch (GeneralException e) {
                System.out.println(e.getMessage());
            }
        });
        repo.setPrgList(prgList);
    }

    public void allSteps() throws GeneralException {
        try {
            for (var prg : repo.getPrgList())
                prg.typeCheck();

            executor = Executors.newFixedThreadPool(2);

            var prgList = removeCompletedPrgs(repo.getPrgList());

            prgList.forEach(prg -> {
                try {
                    repo.logPrgStateExec(prg);
                    if (displayFlag)
                        displayCurrentState(prg);
                } catch (GeneralException e) {
                    System.out.println(e.getMessage());
                }
            });

            while (!prgList.isEmpty()) {
                conservativeGarbageCollector(prgList);
                oneStepForAllPrgs(prgList);
                prgList = removeCompletedPrgs(repo.getPrgList());
            }

            executor.shutdownNow();

            repo.setPrgList(prgList);
        }
        catch (InterruptedException e) {
            throw new GeneralException(e.getMessage());
        }
    }

    /*public void executeAllSteps() throws GeneralException {
        var prg = repo.getCurrentProgram();
        var exeStack = prg.getExeStack();
        repo.logPrgStateExec();

        if (displayFlag)
            displayCurrentState(prg);

        while (!exeStack.isEmpty()) {
            executeOneStep(prg);
            repo.logPrgStateExec();
            prg.getHeap().setContents(garbageCollector(prg.getSymTable(), prg.getHeap()));
        }

        System.out.println("Final output: " + prg.outToString());
    }*/

    public void displayCurrentState(PrgState state) {
        System.out.println(state.toString() + "\n");
    }

    public void addProgram(IStmt stmt) {
        repo.addProgram(new PrgState(stmt));
    }

    List<PrgState> removeCompletedPrgs(List<PrgState> inPrgList) {
        return inPrgList.stream()
                .filter(PrgState::isNotCompleted)
                .collect(Collectors.toList());
    }

    private void conservativeGarbageCollector(List<PrgState> prgList) throws GeneralException {
        if (prgList.isEmpty())
            throw new GeneralException("Program list is empty.");

        var newMap = new HashMap<Integer, IValue>();
        var heap = prgList.getFirst().getHeap(); // they ALL share the same heap so it's okay

        for (var prg : prgList) {
            var map = garbageCollector(prg.getSymTable(), heap);
            for (var key : map.keySet())
                if (!newMap.containsKey(key))
                    newMap.put(key, map.get(key));
        }

        heap.setContents(newMap);
    }

    private Map<Integer, IValue> garbageCollector(IADTDictionary<String, IValue> symTable, IADTHeap heap) throws GeneralException {
        try {
            var newMap = new HashMap<Integer, IValue>();

            for (var key : symTable.keys()) {
                var val = symTable.get(key);
                if (val instanceof RefValue) {
                    var ref = (RefValue) val;
                    if (ref.getAddr() == 0)
                        continue;

                    var refVal = heap.get(ref.getAddr());
                    newMap.put(ref.getAddr(), refVal);

                    while (refVal instanceof RefValue) {
                        ref = (RefValue) refVal;
                        if (ref.getAddr() == 0)
                            break;
                        refVal = heap.get(ref.getAddr());
                        newMap.put(ref.getAddr(), refVal);
                    }
                }
            }
            return newMap;
        } catch (ADTException _) {
            throw new GeneralException("Garbage collector error.");
        }
    }
}
