package com.esiea.pootd2.commands;

public class ErrorCommand extends Command {
    private String message;

    public ErrorCommand(String message) {
        super();
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
