package org.example;

import java.util.Scanner;

import static org.example.util.InputControl.verifEntry;

public class Main {
    /**
     * point de démarage du jeu
     * @param args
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
