package com.esiea.pootd2.parsers;

import com.esiea.pootd2.commands.*;
import java.util.Arrays;

public class CommandParser implements ICommandParser {
    @Override
    public Command parse(String commandStr) {
        String[] arguments = splitArguments(commandStr);

        if (arguments.length == 0 || arguments[0].isEmpty()) {
            return new ErrorCommand("Empty command");
        }

        return mapCommand(arguments);
    }

    private String[] splitArguments(String commandStr) {
        return commandStr.split("\\s+");
    }

    private Command mapCommand(String[] args) {
        String commandName = args[0];

        switch (commandName) {
            case "ls" :
                return new ListCommand();

            case "cd" :
                if (args.length < 2) {
                    return new ChangeDirectoryCommand("");
                }
                return new ChangeDirectoryCommand(args[1]);

            case "mkdir" :
                if (args.length < 2) {
                    return new ErrorCommand("Error number of argument");
                }
                return new MakeDirectoryCommand(args[1]);

            case "touch" :
                if (args.length < 2) {
                    return new ErrorCommand("Missing argument for touch");
                }
                return new TouchCommand(args[1]);

            default :
                return new ErrorCommand("Unknown command " + commandName);

        }
    }
}
