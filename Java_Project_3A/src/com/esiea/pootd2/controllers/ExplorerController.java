package com.esiea.pootd2.controllers;

import com.esiea.pootd2.models.*;
import com.esiea.pootd2.commands.*;
import com.esiea.pootd2.parsers.*;
import java.util.ArrayList;

public class ExplorerController implements IExplorerController {
    private FolderInode currentDirectory;
    private FolderInode root;
    private final CommandParser parser;

    public ExplorerController() {
        root = new FolderInode("/");
        currentDirectory = new FolderInode("/");
        parser = new CommandParser();
    }

    @Override
    public String executeCommand(String commandStr) {
        Command command = parser.parse(commandStr);

        if (command instanceof ListCommand) {
            return doCommand((ListCommand) command);
        }
        else if (command instanceof ChangeDirectoryCommand) {
            return doCommand((ChangeDirectoryCommand) command);
        }
        else if (command instanceof MakeDirectoryCommand) {
            return doCommand((MakeDirectoryCommand) command);
        }
        else if (command instanceof TouchCommand) {
            return doCommand((TouchCommand) command);
        }
        else if (command instanceof ErrorCommand) {
            return doCommand((ErrorCommand) command);
        }

        return "Error unknown in executeCommand method";
    }

    public String getCurrentPath() {
        FolderInode temp = currentDirectory;
        StringBuilder path = new StringBuilder();

        while (temp != null) {

            if (temp.getParent() == null) {
                path.insert(0, "~");
            }
            else {
                path.insert(0, "/" + temp.getName());
            }

            temp = temp.getParent();
        }

        return path.toString();
    }

    private String doCommand(ListCommand cmd) {
        StringBuilder sb = new StringBuilder();
        ArrayList<Inode> children = (ArrayList<Inode>) currentDirectory.getInodes();

        if (children.isEmpty()) {
            return "(Dossier vide)";
        }

        for (Inode child : children) {
            sb.append(child.getName())
                    .append(" (")
                    .append(child.getSize())
                    .append(" octets)\n");
        }
        return sb.toString().trim();
    }

    private String doCommand(ChangeDirectoryCommand cmd) {
        String targetName = cmd.getPath();

        if (targetName.equals("..")) {
            if (currentDirectory.getParent() != null) {
                currentDirectory = currentDirectory.getParent();
                return "Retour au dossier parent.";
            } else {
                return "Déjà à la racine.";
            }
        }

        if (targetName.isEmpty()) {
            currentDirectory = root;
            return "Retour à la racine.";
        }

        for (Inode child : currentDirectory.getInodes()) {
            if (child.getName().equals(targetName)) {
                if (child instanceof FolderInode) {
                    currentDirectory = (FolderInode) child;
                    return "";
                } else {
                    return "Erreur : " + targetName + " est un fichier, pas un dossier.";
                }
            }
        }

        return "Erreur : Dossier '" + targetName + "' introuvable.";
    }

    private String doCommand(MakeDirectoryCommand cmd) {
        String folderName = cmd.getFolderName();
        FolderInode newFolder = new FolderInode(folderName);
        currentDirectory.addInode(newFolder);
        return "Dossier '" + folderName + "' créé.";
    }

    private String doCommand(TouchCommand cmd) {
        String fileName = cmd.getFileName();
        FileInode newFile = new FileInode(fileName);
        currentDirectory.addInode(newFile);
        return "Fichier '" + fileName + "' créé.";
    }

    private String doCommand(ErrorCommand cmd) {
        return "Erreur : " + cmd.getMessage();
    }
}
