package com.esiea.pootd2.commands;

public class TouchCommand extends Command {
    private String fileName;

    public TouchCommand(String fileName) {
        super();
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }
}
