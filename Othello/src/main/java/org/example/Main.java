package org.example;

import static org.example.util.InputControl.verifEntry;

public class Main {
    /**
     * Point de démarage du jeu
     * @param args arguments de démarage
     */
    public static void main(String[] args) {
        System.out.println("=================== BIENVENUE ! ===================");
        int nb = verifEntry("Souhaitez-vous jouer contre un joueur [0] ou contre John [1] :");
        if(nb==0) {
            PVP.start();
        }else{
            PVE.start();
        }
    }
}
