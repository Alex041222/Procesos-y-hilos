package practica;

import java.util.Scanner;

public class cFilPrincipal {

    public static void main(String[] pArguments) {

        Scanner sc = new Scanner(System.in);

        int maxFills = 24;
        int numFills = 0;

        System.out.print("Introdueix el nombre de processos fills (max " + maxFills + "): ");
        numFills = sc.nextInt();

        if (numFills > maxFills) {
            System.out.println("Número massa gran. S'estableix a " + maxFills);
            numFills = maxFills;
        }

        Thread[] fils = new Thread[numFills];

        System.out.println("Creant " + numFills + " processos fills...");

        for (int i = 0; i < numFills; i++) {

            cFil vObjecteFil = new cFil("Fill #" + (i + 1));

            vObjecteFil.sTemporitzacio(200 + i * 200);
            
          //alternativa: innecessari
            fils[i] = new Thread(vObjecteFil);
            
          //alternativa: vObjecteFil
            fils[i].start();
        }

        for (int i = 0; i < numFills; i++) {
            try {
                fils[i].join();
            } catch (InterruptedException e) {}
        }

        System.out.println("Tots els processos fills han acabat.");
        System.out.println("Procés pare finalitzat.");
    }
}