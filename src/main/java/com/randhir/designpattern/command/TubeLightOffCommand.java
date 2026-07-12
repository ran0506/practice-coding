package com.randhir.designpattern.command;

public class TubeLightOffCommand implements Command {

    TubeLight tubeLight ;

    public TubeLightOffCommand(TubeLight tubeLight){
        this.tubeLight = tubeLight;
    }
    @Override
    public void execute() {
        tubeLight.switchOff();
    }
}
