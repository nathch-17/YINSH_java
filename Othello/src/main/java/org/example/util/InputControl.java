package org.example.util;

import java.util.Scanner;

public class InputControl {

    /**
     * Envoie un message dans le terminal et récupère l'entrée de l'utilisateur pour vérifier si elle est bien un nombre
     * @param message a affiché avant de récupérer l'entrée utilisateur
     * @return le nombre d'entré par l'utilisateur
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
