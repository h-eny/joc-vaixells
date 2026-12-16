

import java.util.Random;
import java.util.Scanner;

public class LAIA {

    public static void main(String[] args) {
        System.out.println("¡Bienvenido al juego de los barcos!");
        char[][] taulell = new char[4][4];
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        // 1. Omplim el taulell de 4x4 amb aigua '~'
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                taulell[i][j] = '*';
            }
        }

        // 2. Posició aleatòria del vaixell (0 a 3)
        int filaVaixell = rand.nextInt(4);
        int colVaixell = rand.nextInt(4);

        int intents = 0;
        boolean encertat = false;

        while (!encertat) {
            // Pintar taulell
            System.out.println("  1 2 3 4");
            char[] lletres = {'A', 'B', 'C', 'D'};
            for (int i = 0; i < 4; i++) {
                System.out.print(lletres[i] + " ");
                for (int j = 0; j < 4; j++) {
                    System.out.print(taulell[i][j] + " ");
                }
                System.out.println();
            }

            // 3. Demanar coordenada (ex: B1, A4)
            System.out.print("Coordenada (ex. B1, A4): ");
            String coord = sc.nextLine().toUpperCase();

            char lletra = coord.charAt(0);
            char num = coord.charAt(1);

            int fila = 0;
            if (lletra == 'A') fila = 0;
            else if (lletra == 'B') fila = 1;
            else if (lletra == 'C') fila = 2;
            else if (lletra == 'D') fila = 3;

            int col = Character.getNumericValue(num) - 1;
            intents++;

            // 5. Comprovar si encerta
            if (fila == filaVaixell && col == colVaixell) {
                taulell[fila][col] = 'X';
                encertat = true;
                System.out.println("GUANYA: TOCAT i ENFONSAT!");
                char lletraVaixell = lletres[filaVaixell];
                System.out.println("Posició del vaixell: " + lletraVaixell + (colVaixell + 1));
            } else {
                // 4. Si no l'encerta
                taulell[fila][col] = 'O';
                System.out.println(coord + " = AIGUA");
            }
        }

        // 6. Mostrar intents
        System.out.println("Intents: " + intents);
        sc.close();
    }
}

