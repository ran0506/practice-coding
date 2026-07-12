package com.randhir.designpattern.command;

public class TubeLightController {
    private Command command;

    public TubeLightController(Command command){
        this.command = command;
    }

    public void executeCommand(){
        command.execute();
    }
}
