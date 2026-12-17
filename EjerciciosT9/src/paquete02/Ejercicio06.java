/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String[] cafes = new String[3];
        cafes[0] = "Café tradicional";
        cafes[1] = "Café francés";
        cafes[2] = "Café alemán";

        double[] precios = new double[3];
        precios[0] = 1.5;
        precios[1] = 2.1;
        precios[2] = 2.3;

        String reporte = "El usuario ha comprado:\n\n";
        double totalPagar = 0;
        boolean salir = true;

        int opcion;
        int aux;
        double subtotal;
        int salir1;

        while (salir) {

            for (int i = 0; i < cafes.length; i = i + 1) {
                System.out.printf("%s ($%.2f)%n",
                         cafes[i], precios[i]);
            }

            System.out.println("Ingrese su opcion de cafe:");
            opcion = entrada.nextInt();

            while (opcion < 0 || opcion > 3) {
                System.out.println("Ingrese su opcion de cafe:");
                opcion = entrada.nextInt();
            }

            aux = opcion - 1;

            System.out.printf("Ingrese el número de tazas de %s : ", cafes[aux]);
            int tazas = entrada.nextInt();
            while (tazas <= 0) {
                System.out.print("Ingrese al menos 1 taza: ");
                tazas = entrada.nextInt();
            }

            subtotal = tazas * precios[aux];
            totalPagar = totalPagar + subtotal;

            reporte = String.format("%s%s (%d tazas), valor a cancelar: %.2f\n",
                    reporte, cafes[aux], tazas, subtotal);

            System.out.println("Desea salir, ingrese 0");
            salir1 = entrada.nextInt();
            if (salir1 == 0) {

                salir = false;
            }

        }
        reporte = String.format("%s\nEl total a pagar es:%.2f", reporte, totalPagar);
        System.out.printf("%s",reporte);
    }

}
