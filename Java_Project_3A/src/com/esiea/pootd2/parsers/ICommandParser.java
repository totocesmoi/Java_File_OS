package com.esiea.pootd2.parsers;

import com.esiea.pootd2.commands.Command;

public interface ICommandParser {
    Command parse(String commandStr);
}
