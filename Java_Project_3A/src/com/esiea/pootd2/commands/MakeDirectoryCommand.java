package com.esiea.pootd2.commands;

public class MakeDirectoryCommand extends Command {
    private String folderName;

    public MakeDirectoryCommand(String folderName) {
        super();
        this.folderName = folderName;
    }

    public String getFolderName() {
        return folderName;
    }
}
