package com.randhir.designpattern.command;

public class TubeLightCommandInvoker {
    public static void main(String[] args) {
        TubeLight tubeLight = new TubeLight();
        TubeLightOffCommand tubeLightOffCommand = new TubeLightOffCommand(tubeLight);
        TubeLightController controller = new TubeLightController(tubeLightOffCommand);
        controller.executeCommand();

        TubeLightOnCommand tubeLightOnCommand = new TubeLightOnCommand(tubeLight);
        controller = new TubeLightController(tubeLightOnCommand);
        controller.executeCommand();
    }
}
