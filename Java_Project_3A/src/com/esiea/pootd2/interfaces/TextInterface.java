package com.esiea.pootd2.interfaces;

import com.esiea.pootd2.controllers.IExplorerController;

import java.util.Scanner;

public class TextInterface implements IUserInterface{
    private final IExplorerController controller;

    public TextInterface(IExplorerController controller) {
        this.controller = controller;
    }

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("--- File Explorer ---");
        System.out.println("Write 'exit' to leave the app.");

        while(running) {
            String path = controller.getCurrentPath();
            System.out.print(path + " > ");

            if (scanner.hasNextLine()) {
                String input = scanner.nextLine();

                if (input.trim().toLowerCase().equals("exit")) {
                    running = false;
                    continue;
                }

                String result = controller.executeCommand(input);
                if (result != null && !result.isEmpty()) {
                    System.out.println(result);
                }
            }
            else {
                break;
            }
        }

        scanner.close();
        System.out.println("The app will be closed.");
    }
}
