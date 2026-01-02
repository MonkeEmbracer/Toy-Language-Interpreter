package model.prgstate;

import exceptions.ADTException;
import exceptions.GeneralException;
import exceptions.StatementException;
import model.adts.*;
import model.statements.IStmt;
import model.values.IValue;
import model.values.StringValue;

import java.io.BufferedReader;

public class PrgState {
    IADTStack<IStmt> exeStack;
    IADTDictionary<String, IValue> symTable;
    IADTList<IValue> out;
    IADTDictionary<StringValue, BufferedReader> fileTable;
    IADTHeap heap;
    public final int id;
    private static int lastId = 0;

    public PrgState(IStmt stmt) {
        exeStack = new ADTStack<>();
        symTable = new ADTDictionary<>();
        out = new ADTList<>();
        fileTable = new ADTDictionary<>();
        heap = new ADTHeap();
        exeStack.push(stmt);
        id = newId();
    }

    public PrgState(IADTStack<IStmt> exeStack, IADTDictionary<String, IValue> symTable, IADTList<IValue> out,
                    IADTDictionary<StringValue, BufferedReader> fileTable, IADTHeap heap, IStmt stmt) {
        this.exeStack = exeStack;
        this.symTable = symTable;
        this.out = out;
        this.fileTable = fileTable;
        this.heap = heap;
        exeStack.push(stmt);
        id = newId();
    }

    public IADTStack<IStmt> getExeStack() { return exeStack; }
    public IADTDictionary<String, IValue> getSymTable() { return symTable; }
    public IADTList<IValue> getOut() { return out; }
    public IADTDictionary<StringValue, BufferedReader> getFileTable() { return fileTable; }
    public IADTHeap getHeap() { return heap; }
    public void setExeStack(IADTStack<IStmt> exeStack) { this.exeStack = exeStack; }
    public void setSymTable(IADTDictionary<String, IValue> symTable) { this.symTable = symTable; }
    public void setOut(IADTList<IValue> out) { this.out = out; }
    public void setFileTable(IADTDictionary<StringValue, BufferedReader> fileTable) { this.fileTable = fileTable; }
    public void setHeap(IADTHeap heap) { this.heap = heap; }

    @Override
    public String toString() {
        return  "Program #" + id +
                "\nExecution stack: " + exeStackToString() +
                "\nSymbol table: " + symTableToString() +
                "\nHeap: " + heapToString() +
                "\nOutput: " + outToString() + "\n";
    }

    private String exeStackToString() {
        var returnString = "{ ";

        for (var stmt : exeStack) {
            returnString += stmt.toString() + " | ";
        }
        if (returnString.length() > 3)
            returnString = returnString.substring(0, returnString.length() - 3);
        returnString += " }";

        return returnString;
    }

    private String symTableToString() {
        var returnString = "{ ";

        var keys = symTable.keys();
        for (var key : keys) {
            returnString += key + " = " + symTable.get(key) + ", ";
        }
        if (returnString.length() > 2)
            returnString = returnString.substring(0, returnString.length() - 2);
        returnString += " }";

        return returnString;
    }

    public String outToString() {
        var returnString = "{ ";

        for (var value : out) {
            returnString += value.toString() + ", ";
        }
        if (returnString.length() > 2)
            returnString = returnString.substring(0, returnString.length() - 2);
        returnString += " }";

        return returnString;
    }

    public String heapToString() {
        var returnString = "{ ";

        var keys = heap.keys();
        for (var key : keys) {
            try {
                returnString += key + " -> " + heap.get(key) + ", ";
            } catch (ADTException _) {}
        }
        if (returnString.length() > 2)
            returnString = returnString.substring(0, returnString.length() - 2);
        returnString += " }";

        return returnString;
    }

    public String logString() {
        var returnString = "///*** PROGRAM #" + id + " ***///\n";
        returnString += "|--- EXE STACK ---|\n";
        for (var stmt : exeStack)
            returnString += stmt.toString() + "\n";

        returnString += "\n|--- SYM TABLE ---|\n";
        for (var key : symTable.keys())
            returnString += key + " -> " + symTable.get(key) + "\n";

        returnString += "\n|--- OUT ---|\n";
        for (var value : out)
            returnString += value.toString() + "\n";

        returnString += "\n|--- FILE TABLE ---|\n";
        for (var filename : fileTable.keys())
            returnString += filename + "\n";

        returnString += "\n|--- HEAP ---|\n";
        for (var key : heap.keys())
            try {
                returnString += key + " -> " + heap.get(key) + "\n";
            } catch (ADTException _) {}

        returnString += "\n\n";
        return returnString;
    }

    public boolean isNotCompleted() {
        return !exeStack.isEmpty();
    }

    public PrgState oneStep() throws GeneralException {
        if (exeStack.isEmpty())
            throw new GeneralException("Program execution stack is empty.");

        var stmt = exeStack.pop();
        return stmt.execute(this);
    }

    private static synchronized int newId() {
        lastId++;
        return lastId;
    }

    public void typeCheck() throws StatementException {
        for (var stmt : exeStack)
            stmt.typeCheck(new ADTDictionary<>());
    }
}
