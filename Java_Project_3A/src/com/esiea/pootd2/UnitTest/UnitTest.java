package com.esiea.pootd2.UnitTest;

import com.esiea.pootd2.models.*;
import com.esiea.pootd2.commands.*;
import com.esiea.pootd2.parsers.*;
import com.esiea.pootd2.controllers.*;

public class UnitTest {
    public UnitTest() {
    }

    public void Etape1() {
        FolderInode root = new FolderInode("/");
        FolderInode folder1 = new FolderInode("POO");
        FolderInode folder2 = new FolderInode("TD2");
        root.addInode(folder1);
        folder1.addInode(folder2);
        FileInode file1 = new FileInode("TD1.pdf");

        FileInode file2 = new FileInode("Main.java");
        FileInode file3 = new FileInode("Main.class");
        folder1.addInode(file1);
        folder2.addInode(file2);
        folder2.addInode(file3);
    }

    public void Etape4() {
        System.out.println("--- Test Etape 4 : Commandes ---");

        Command c1 = new ListCommand();
        if (c1 instanceof ListCommand) {
            System.out.println("[OK] c1 est bien une instance de ListCommand.");
        } else {
            System.out.println("[ERREUR] c1 n'est pas une ListCommand.");
        }

        Command c2 = new ChangeDirectoryCommand("../home");
        String path = ((ChangeDirectoryCommand) c2).getPath();
        if ("../home".equals(path)) {
            System.out.println("[OK] c2 contient le bon chemin : " + path);
        } else {
            System.out.println("[ERREUR] c2 chemin attendu '../home', reçu : " + path);
        }

        Command c3 = new MakeDirectoryCommand("Documents");
        String dirName = ((MakeDirectoryCommand) c3).getFolderName();
        if ("Documents".equals(dirName)) {
            System.out.println("[OK] c3 va créer le dossier : " + dirName);
        } else {
            System.out.println("[ERREUR] c3 nom attendu 'Documents', reçu : " + dirName);
        }

        Command c4 = new TouchCommand("Photo_de_vacances.png");
        String fileName = ((TouchCommand) c4).getFileName();
        if ("Photo_de_vacances.png".equals(fileName)) {
            System.out.println("[OK] c4 va créer le fichier : " + fileName);
        } else {
            System.out.println("[ERREUR] c4 fichier attendu 'Photo_de_vacances.png', reçu : " + fileName);
        }

        Command c5 = new ErrorCommand("Internal error");
        String errorMsg = ((ErrorCommand) c5).getMessage();
        if ("Internal error".equals(errorMsg)) {
            System.out.println("[OK] c5 contient l'erreur : " + errorMsg);
        } else {
            System.out.println("[ERREUR] c5 erreur attendue 'Internal error', reçu : " + errorMsg);
        }

        System.out.println("--- Fin du test ---");
    }

    public void Etape5() {
        CommandParser parser = new CommandParser();
        Command c;

        System.out.println("=== DÉBUT DES TESTS DU PARSER ===\n");

        c = parser.parse("mkdir MonDossier");
        if (c instanceof MakeDirectoryCommand) {
            System.out.println("Test 1 (mkdir) : SUCCÈS - Command détectée.");
        } else {
            System.out.println("Test 1 (mkdir) : ÉCHEC - Attendu: MakeDirectoryCommand, Reçu: " + c.getClass().getSimpleName());
        }

        c = parser.parse("ls");
        if (c instanceof ListCommand) {
            System.out.println("Test 2 (ls) : SUCCÈS - Command détectée.");
        } else {
            System.out.println("Test 2 (ls) : ÉCHEC - Attendu: ListCommand");
        }

        c = parser.parse("touch fichier.txt");
        if (c instanceof TouchCommand) {
            System.out.println("Test 3 (touch) : SUCCÈS - Command détectée.");
        } else {
            System.out.println("Test 3 (touch) : ÉCHEC - Attendu: TouchCommand");
        }

        c = parser.parse("cd monProjet");
        if (c instanceof ChangeDirectoryCommand) {
            System.out.println("Test 4 (cd + arg) : SUCCÈS - Command détectée.");
        } else {
            System.out.println("Test 4 (cd + arg) : ÉCHEC - Attendu: ChangeDirectoryCommand");
        }

        c = parser.parse("cd");
        if (c instanceof ChangeDirectoryCommand) {
            System.out.println("Test 5 (cd vide) : SUCCÈS - Gère le retour à la racine/home.");
        } else {
            System.out.println("Test 5 (cd vide) : ÉCHEC - Devrait renvoyer ChangeDirectoryCommand");
        }

        System.out.println("\n--- TESTS DE GESTION D'ERREURS ---\n");

        c = parser.parse("ping 192.168.1.1");
        if (c instanceof ErrorCommand) {
            System.out.println("Test 6 (Inconnu) : SUCCÈS - Erreur détectée correctement.");
        } else {
            System.out.println("Test 6 (Inconnu) : ÉCHEC - Aurait dû renvoyer ErrorCommand");
        }

        c = parser.parse("mkdir");
        if (c instanceof ErrorCommand) {
            System.out.println("Test 7 (mkdir vide) : SUCCÈS - Erreur d'argument détectée.");
        } else {
            System.out.println("Test 7 (mkdir vide) : ÉCHEC - Aurait dû renvoyer ErrorCommand (argument manquant)");
        }

        c = parser.parse("touch");
        if (c instanceof ErrorCommand) {
            System.out.println("Test 8 (touch vide) : SUCCÈS - Erreur d'argument détectée.");
        } else {
            System.out.println("Test 8 (touch vide) : ÉCHEC - Aurait dû renvoyer ErrorCommand");
        }

        System.out.println("\n--- TESTS DE ROBUSTESSE (Espaces) ---\n");

        c = parser.parse("   mkdir    DossierEspacé   ");
        if (c instanceof MakeDirectoryCommand) {
            System.out.println("Test 9 (Espaces) : SUCCÈS - Le parser nettoie bien les entrées.");
        } else {
            System.out.println("Test 9 (Espaces) : ÉCHEC - Le parsing a échoué avec des espaces multiples.");
        }

        System.out.println("\n=== FIN DES TESTS ===");
    }

    public void Etape6() {
        ExplorerController controller = new ExplorerController();

        System.out.println("--- TEST CONTROLEUR ---");

        // 1. Création (mkdir)
        System.out.println("> mkdir Documents");
        System.out.println(controller.executeCommand("mkdir Documents"));

        // 2. Création fichier (touch)
        System.out.println("> touch image.png");
        System.out.println(controller.executeCommand("touch image.png"));

        // 3. Vérification (ls) - Doit afficher Documents et image.png
        System.out.println("> ls");
        System.out.println(controller.executeCommand("ls"));

        // 4. Navigation (cd)
        System.out.println("> cd Documents");
        System.out.println(controller.executeCommand("cd Documents"));

        // 5. Vérification que le dossier est vide (car on vient de le créer)
        System.out.println("> ls (dans Documents)");
        System.out.println(controller.executeCommand("ls"));

        // 6. Création dans le sous-dossier
        System.out.println("> touch secret.txt");
        System.out.println(controller.executeCommand("touch secret.txt"));

        System.out.println("> ls (après touch)");
        System.out.println(controller.executeCommand("ls"));

        // 7. Retour arrière
        System.out.println("> cd ..");
        System.out.println(controller.executeCommand("cd .."));

    }
}


