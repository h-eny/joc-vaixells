import java.util.Random;
import java.util.Scanner;



public class DUCKHUNTER {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        System.out.println("\r\n" + //
                        "██████╗░██╗░░░██╗░█████╗░██╗░░██╗██╗░░██╗██╗░░░██╗███╗░░██╗████████╗███████╗██████╗░\r\n" + //
                        "██╔══██╗██║░░░██║██╔══██╗██║░██╔╝██║░░██║██║░░░██║████╗░██║╚══██╔══╝██╔════╝██╔══██╗\r\n" + //
                        "██║░░██║██║░░░██║██║░░╚═╝█████═╝░███████║██║░░░██║██╔██╗██║░░░██║░░░█████╗░░██████╔╝\r\n" + //
                        "██║░░██║██║░░░██║██║░░██╗██╔═██╗░██╔══██║██║░░░██║██║╚████║░░░██║░░░██╔══╝░░██╔══██╗\r\n" + //
                        "██████╔╝╚██████╔╝╚█████╔╝██║░╚██╗██║░░██║╚██████╔╝██║░╚███║░░░██║░░░███████╗██║░░██║\r\n" + //
                        "╚═════╝░░╚═════╝░░╚════╝░╚═╝░░╚═╝╚═╝░░╚═╝░╚═════╝░╚═╝░░╚══╝░░░╚═╝░░░╚══════╝╚═╝░░╚═╝");
        System.out.println("Escull entre 20 i 40 la mida X (amplada).");
        int ancho = sc.nextInt();
        System.out.println("Escull entre 10 i 20 la mida Y (alçada).");
        int altura = sc.nextInt();
        sc.nextLine(); 

        String[][] tabla = new String[altura][ancho];
        for (int i = 0; i < altura; i++) {
            for (int j = 0; j < ancho; j++) {
                tabla[i][j] = "|_|";
            }
        }

        int jFila = random.nextInt(altura);
        int jCol = random.nextInt(ancho);

        int pFila = random.nextInt(altura);
        int pCol = random.nextInt(ancho);

        int gFila = random.nextInt(altura);
        int gCol = random.nextInt(ancho);

        int xFila = random.nextInt(altura);
        int xCol = random.nextInt(ancho);

        tabla[jFila][jCol] = "|J|";
        tabla[gFila][gCol] = "|G|";
        tabla[pFila][pCol] = "|P|";
        tabla[xFila][xCol] = "|X|";

        System.out.print(" ");
        String linea = "___".repeat(ancho);
        System.out.println(linea);

        for (int i = 0; i < altura; i++) {
            System.out.print("|");
            for (int j = 0; j < ancho; j++) {
                System.out.print(tabla[i][j]);
            }
            System.out.print("|");
            System.out.println(" ");
        }


        boolean rescatado = false;
        boolean perdido = false;
        boolean acertado = false;

        do {
            System.out.println("Per moure el jugador, utiliza A(esquerra) D(dreta) S(abaix) i W(amunt)");
            String movimento = sc.nextLine();
            switch (movimento) {
                case "A", "a":
                    if (jCol > 0) jCol--;
                    break;
                case "D", "d":
                    if (jCol < ancho - 1) jCol++;
                    break;
                case "S", "s":
                    if (jFila < altura - 1) jFila++;
                    break;
                case "W", "w":
                    if (jFila > 0) jFila--;
                    break;
            }

            if (jFila == pFila && jCol == pCol) {
                rescatado = true;
            }
            if (jFila == gFila && jCol == gCol) {
                perdido = true;
            }

            
            if (gFila < pFila) gFila++;
            else if (gFila > pFila) gFila--;
            if (gCol < pCol) gCol++;
            else if (gCol > pCol) gCol--;

            if (pFila == gFila && pCol == gCol && !rescatado) {
                perdido = true;
            }
            if (jFila == gFila && jCol == gCol) {
                perdido = true;
            }

            acertado = rescatado || perdido;

            System.out.print(" ");
            String linea2 = "___".repeat(ancho);
            System.out.println(linea2);
            for (int i = 0; i < altura; i++) {
                for (int j = 0; j < ancho; j++) {
                    tabla[i][j] = "|_|";
                }
            }

            tabla[xFila][xCol] = "|X|";
            tabla[gFila][gCol] = "|G|";
            if (!rescatado) tabla[pFila][pCol] = "|P|";
            tabla[jFila][jCol] = "|J|";

            for (int i = 0; i < altura; i++) {
                System.out.print("|");
                for (int j = 0; j < ancho; j++) {
                    System.out.print(tabla[i][j]);
                }
                System.out.print("|");
                System.out.println(" ");
            }

        } while (!acertado);

        if (rescatado && !perdido) {
            acertado = false;
            do {
                System.out.println("Per moure el jugador, utiliza A(esquerra) D(dreta) S(abaix) i W(amunt).ssss");
                String movimento2 = sc.nextLine();
                switch (movimento2) {
                    case "A", "a":
                        if (jCol > 0) jCol--; 
                        break;
                    case "D", "d":
                        if (jCol < ancho - 1) jCol++;
                        break;
                    case "S", "s":
                        if (jFila < altura - 1) jFila++;
                        break;
                    case "W", "w":
                        if (jFila > 0) jFila--;
                        break;
                }

              
                pFila = jFila;
                pCol = jCol;

                
                if (gFila < jFila) gFila++;
                else if (gFila > jFila) gFila--;
                if (gCol < jCol) gCol++;
                else if (gCol > jCol) gCol--;

                if (jFila == gFila && jCol == gCol) {
                    perdido = true;
                }
                acertado = (jFila == xFila && jCol == xCol) || perdido;

                System.out.print(" ");
                String linea3 = "___".repeat(ancho);
                System.out.println(linea3);
                for (int i = 0; i < altura; i++) {
                    for (int j = 0; j < ancho; j++) {
                        tabla[i][j] = "|_|";
                    }
                }

                tabla[xFila][xCol] = "|X|";
                tabla[gFila][gCol] = "|G|";
                tabla[jFila][jCol] = "|J|";

                for (int i = 0; i < altura; i++) {
                    System.out.print("|");
                    for (int j = 0; j < ancho; j++) {
                        System.out.print(tabla[i][j]);
                    }
                    System.out.print("|");
                    System.out.println(" ");
                }

            } while (!acertado);
        }

        if (jFila == xFila && jCol == xCol && !perdido) {
            System.out.println("\r\n" + //
                                "███████╗███████╗██╗░░░░░██╗░█████╗░██╗████████╗░█████╗░████████╗░██████╗  ███████╗███████╗░██████╗\r\n" + //
                                "██╔════╝██╔════╝██║░░░░░██║██╔══██╗██║╚══██╔══╝██╔══██╗╚══██╔══╝██╔════╝  ██╔════╝██╔════╝██╔════╝\r\n" + //
                                "█████╗░░█████╗░░██║░░░░░██║██║░░╚═╝██║░░░██║░░░███████║░░░██║░░░╚█████╗░  █████╗░░█████╗░░╚█████╗░\r\n" + //
                                "██╔══╝░░██╔══╝░░██║░░░░░██║██║░░██╗██║░░░██║░░░██╔══██║░░░██║░░░░╚═══██╗  ██╔══╝░░██╔══╝░░░╚═══██╗\r\n" + //
                                "██║░░░░░███████╗███████╗██║╚█████╔╝██║░░░██║░░░██║░░██║░░░██║░░░██████╔╝  ██║░░░░░███████╗██████╔╝\r\n" + //
                                "╚═╝░░░░░╚══════╝╚══════╝╚═╝░╚════╝░╚═╝░░░╚═╝░░░╚═╝░░╚═╝░░░╚═╝░░░╚═════╝░  ╚═╝░░░░░╚══════╝╚═════╝░\r\n" + //
                                "\r\n" + //
                                "░██████╗░██╗░░░██╗░█████╗░███╗░░██╗██╗░░░██╗░█████╗░████████╗\r\n" + //
                                "██╔════╝░██║░░░██║██╔══██╗████╗░██║╚██╗░██╔╝██╔══██╗╚══██╔══╝\r\n" + //
                                "██║░░██╗░██║░░░██║███████║██╔██╗██║░╚████╔╝░███████║░░░██║░░░\r\n" + //
                                "██║░░╚██╗██║░░░██║██╔══██║██║╚████║░░╚██╔╝░░██╔══██║░░░██║░░░\r\n" + //
                                "╚██████╔╝╚██████╔╝██║░░██║██║░╚███║░░░██║░░░██║░░██║░░░██║░░░\r\n" + //
                                "░╚═════╝░░╚═════╝░╚═╝░░╚═╝╚═╝░░╚══╝░░░╚═╝░░░╚═╝░░╚═╝░░░╚═╝░░░");
        } else {
            System.out.println("\r\n" + //
                                "███████╗███████╗░██████╗  ██████╗░███████╗██████╗░██████╗░██╗░░░██╗████████╗\r\n" + //
                                "██╔════╝██╔════╝██╔════╝  ██╔══██╗██╔════╝██╔══██╗██╔══██╗██║░░░██║╚══██╔══╝\r\n" + //
                                "█████╗░░█████╗░░╚█████╗░  ██████╔╝█████╗░░██████╔╝██║░░██║██║░░░██║░░░██║░░░\r\n" + //
                                "██╔══╝░░██╔══╝░░░╚═══██╗  ██╔═══╝░██╔══╝░░██╔══██╗██║░░██║██║░░░██║░░░██║░░░\r\n" + //
                                "██║░░░░░███████╗██████╔╝  ██║░░░░░███████╗██║░░██║██████╔╝╚██████╔╝░░░██║░░░\r\n" + //
                                "╚═╝░░░░░╚══════╝╚═════╝░  ╚═╝░░░░░╚══════╝╚═╝░░╚═╝╚═════╝░░╚═════╝░░░░╚═╝░░░t");
        }
        sc.close();
    }
}
