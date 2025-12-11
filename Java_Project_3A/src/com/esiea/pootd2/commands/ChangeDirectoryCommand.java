package com.esiea.pootd2.commands;

public class ChangeDirectoryCommand extends Command {
    private String path;

    public ChangeDirectoryCommand(String path) {
        super();
        this.path = path;
    }

    public String getPath() {
        return this.path;
    }
}
