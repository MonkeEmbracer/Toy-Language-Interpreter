package view;

import controller.Controller;
import model.expressions.*;
import model.prgstate.PrgState;
import model.statements.*;
import model.types.BoolType;
import model.types.IntType;
import model.types.RefType;
import model.types.StringType;
import model.values.BoolValue;
import model.values.IntValue;
import model.values.StringValue;
import repository.Repository;
import view.command.ExitCommand;
import view.command.RunExample;

public class Interpreter {
    public static void main(String[] args) {
        var menu = new TextMenu();
        menu.addCommand(new ExitCommand("0","exit"));

        // int v; v=2;Print(v)
        IStmt ex1 = new CompStmt(new VarDeclStmt("v",new IntType()),
                new CompStmt(new AssignStmt("v",new ValueExp(new IntValue(2))), new PrintStmt(new VarExp("v"))));
        var prg1 = new PrgState(ex1);
        var repo1 = new Repository("log1.txt");
        var ctr1 = new Controller(repo1, true);
        ctr1.addProgram(ex1);

        //int a;int b; a=2+3*5;b=a+1;Print(b)
        IStmt ex2 = new CompStmt( new VarDeclStmt("a",new IntType()),
                new CompStmt(new VarDeclStmt("b",new IntType()),
                        new CompStmt(new AssignStmt("a", new ArithExp('+',new ValueExp(new IntValue(2)),new ArithExp('*',new ValueExp(new IntValue(3)), new ValueExp(new IntValue(5))))),
                                new CompStmt(new AssignStmt("b",new ArithExp('+',new VarExp("a"), new ValueExp(new IntValue(1)))), new PrintStmt(new VarExp("b"))))));
        var prg2 = new PrgState(ex2);
        var repo2 = new Repository("log2.txt");
        var ctr2 = new Controller(repo2, true);
        ctr2.addProgram(ex2);

        //bool a; int v; a=true;(If a Then v=2 Else v=3);Print(v)
        IStmt ex3 = new CompStmt(new VarDeclStmt("a",new BoolType()),
                new CompStmt(new VarDeclStmt("v", new IntType()),
                        new CompStmt(new AssignStmt("a", new ValueExp(new BoolValue(true))),
                                new CompStmt(new IfStmt(new VarExp("a"),new AssignStmt("v",new ValueExp(new IntValue(2))), new AssignStmt("v", new ValueExp(new IntValue(3)))), new PrintStmt(new VarExp("v"))))));
        var prg3 = new PrgState(ex3);
        var repo3 = new Repository("log3.txt");
        var ctr3 = new Controller(repo3, true);
        ctr3.addProgram(ex3);

        //string varf;
        //varf="test.in";
        //openRFile(varf);
        //int varc;
        //readFile(varf,varc);print(varc);
        //readFile(varf,varc);print(varc)
        //closeRFile(varf)
        IStmt ex4 = new CompStmt(new VarDeclStmt("varf", new StringType()),
                new CompStmt(new AssignStmt("varf", new ValueExp(new StringValue("test.in"))),
                        new CompStmt(new OpenRFile(new VarExp("varf")),
                                new CompStmt(new VarDeclStmt("varc", new IntType()),
                                new CompStmt(new ReadFile(new VarExp("varf"),"varc"),
                                new CompStmt(new PrintStmt(new VarExp("varc")),
                                        new CompStmt(new ReadFile(new VarExp("varf"),"varc"),
                                                new CompStmt(new PrintStmt(new VarExp("varc")),
                                new CloseRFile(new VarExp("varf"))
                                ))))))));

        var prg4 = new PrgState(ex4);
        var repo4 = new Repository("log4.txt");
        var ctr4 = new Controller(repo4, true);
        ctr4.addProgram(ex4);

        /* int a; int b; a=5; b=7; (If a>b Then Print(a) Else Print(b)) */
        IStmt ex5 = new CompStmt(new VarDeclStmt("a", new IntType()),
                new CompStmt(new VarDeclStmt("b", new IntType()),
                        new CompStmt(new AssignStmt("a", new ValueExp(new IntValue(5))),
                                new CompStmt(new AssignStmt("b", new ValueExp(new IntValue(7))),
                                        new IfStmt(new RelationalExp(new VarExp("a"),
                                                new VarExp("b"), ">"),new PrintStmt(new VarExp("a")),
                                                new PrintStmt(new VarExp("b")))))));

        var prg5 = new PrgState(ex5);
        var repo5 = new Repository("log5.txt");
        var ctr5 = new Controller(repo5, true);
        ctr5.addProgram(ex5);

        menu.addCommand(new RunExample("1", ex1.toString(), ctr1));
        menu.addCommand(new RunExample("2", ex2.toString(), ctr2));
        menu.addCommand(new RunExample("3", ex3.toString(), ctr3));
        menu.addCommand(new RunExample("4", ex4.toString(), ctr4));
        menu.addCommand(new RunExample("5", ex5.toString(), ctr5));

        /* Ref int v;new(v,20);Ref Ref int a; new(a,v);print(rH(v));print(rH(rH(a))+5) */
        IStmt ex6 = new CompStmt(new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(new NewStmt("v", new ValueExp(new IntValue(20))),
                new CompStmt(new VarDeclStmt("a", new RefType(new RefType(new IntType()))),
                new CompStmt(new NewStmt("a", new VarExp("v")),
                new CompStmt(new PrintStmt(new ReadHeapExp(new VarExp("v"))),
                new PrintStmt(new ArithExp('+', new ReadHeapExp(new ReadHeapExp(new VarExp("a"))), new ValueExp(new IntValue(5)))
                ))))));

        var prg6 = new PrgState(ex6);
        var repo6 = new Repository("log6.txt");
        var ctr6 = new Controller(repo6, true);
        ctr6.addProgram(ex6);
        menu.addCommand(new RunExample("6", ex6.toString(), ctr6));

        /* Ref int v;new(v,20);print(rH(v)); wH(v,30);print(rH(v)+5); */
        IStmt ex7 = new CompStmt(new VarDeclStmt("v", new RefType(new IntType())),
                new CompStmt(new NewStmt("v", new ValueExp(new IntValue(20))),
                new CompStmt(new PrintStmt(new ReadHeapExp(new VarExp("v"))),
                new CompStmt(new WriteHeapStmt("v", new ValueExp(new IntValue(30))),
                new PrintStmt(new ArithExp('+', new ReadHeapExp(new VarExp("v")), new ValueExp(new IntValue(5)))
                )))));

        var prg7 = new PrgState(ex7);
        var repo7 = new Repository("log7.txt");
        var ctr7 = new Controller(repo7, true);
        ctr7.addProgram(ex7);
        menu.addCommand(new RunExample("7", ex7.toString(), ctr7));

        /* int v; v=4; (while (v>0) print(v);v=v-1);print(v) */
        IStmt ex8 = new CompStmt(new VarDeclStmt("v", new IntType()),
                    new CompStmt(new AssignStmt("v", new ValueExp(new IntValue(4))),
                    new CompStmt(new WhileStmt(new RelationalExp(new VarExp("v"), new ValueExp(new IntValue(0)), ">"),
                            new CompStmt(new PrintStmt(new VarExp("v")),
                            new AssignStmt("v", new ArithExp('-', new VarExp("v"), new ValueExp(new IntValue(1))))
                    )),
                    new PrintStmt(new VarExp("v"))
                )));
        var prg8 = new PrgState(ex8);
        var repo8 = new Repository("log8.txt");
        var ctr8 = new Controller(repo8, true);
        ctr8.addProgram(ex8);
        menu.addCommand(new RunExample("8", ex8.toString(), ctr8));

        /* Ref int v;new(v,20);print(rH(v)); wH(v,30);print(rH(v)+5); */
        IStmt ex9 = new CompStmt(new VarDeclStmt("v", new IntType()),
                    new CompStmt(new VarDeclStmt("a", new RefType(new IntType())),
                    new CompStmt(new AssignStmt("v", new ValueExp(new IntValue(10))),
                    new CompStmt(new NewStmt("a", new ValueExp(new IntValue(22))),
                    new CompStmt(new ForkStmt(
                            new CompStmt(new WriteHeapStmt("a", new ValueExp(new IntValue(30))),
                            new CompStmt(new AssignStmt("v", new ValueExp(new IntValue(32))),
                            new CompStmt(new PrintStmt(new VarExp("v")),
                            new PrintStmt(new ReadHeapExp(new VarExp("a")))
                            )))),
                    new CompStmt(new PrintStmt(new VarExp("v")),
                    new PrintStmt(new ReadHeapExp(new VarExp("a")))
                    ))))));

        var prg9 = new PrgState(ex9);
        var repo9 = new Repository("log9.txt");
        var ctr9 = new Controller(repo9, true);
        ctr9.addProgram(ex9);
        menu.addCommand(new RunExample("9", ex9.toString(), ctr9));

        /* int a; a = true; */
        IStmt ex10 = new CompStmt(new VarDeclStmt("a", new IntType()), new AssignStmt("a", new ValueExp(new BoolValue(true))));
        var prg10 = new PrgState(ex10);
        var repo10 = new Repository("log10.txt");
        var ctr10 = new Controller(repo10, true);
        ctr10.addProgram(ex10);
        menu.addCommand(new RunExample("10", ex10.toString(), ctr10));

        menu.show();
    }
}
