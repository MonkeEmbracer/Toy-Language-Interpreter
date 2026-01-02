package view.command;

import controller.Controller;
import exceptions.GeneralException;

public class RunExample extends Command {
    private final Controller controller;

    public RunExample(String key, String desc, Controller ctr){
        super(key, desc);
        this.controller = ctr;
    }

    @Override
    public void execute() {
        try {
            controller.allSteps();
        }
        catch (GeneralException e) {
            System.out.println(e.getMessage());
        }
    }
}
