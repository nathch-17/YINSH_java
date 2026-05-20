package org.example.util;

import java.util.Scanner;

public class InputControl {

    /**
     * envoie un message dans le terminal et recupère l'entrée de l'utilisateur pour vérifié si elle est bien un nombre
     * @param message
     * @return le nombre entré
     */
    public static int verifEntry(String message){
        System.out.print(message);
        Scanner scanner = new Scanner(System.in);

        while (!scanner.hasNextInt()) {
            System.out.println("Erreur : Ce n'est pas un nombre valide !");

            scanner.next();

            System.out.print("Veuillez entrer un nombre entier : ");
        }

        return scanner.nextInt();
    }
}
