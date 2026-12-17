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
public class Ejercicio05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        double ventas[] = new double[5];
        String[] dias = new String[5];
        dias[0] = "Lunes";
        dias[1] = "Martes";
        dias[2] = "Miércoles";
        dias[3] = "Jueves";
        dias[4] = "Viernes";

        String reporte = "";

        for (int i = 0; i < ventas.length; i++) {
            System.out.printf("Ingrese el valor registrado en el dia %s:",dias[i]);
            ventas[i] = entrada.nextDouble();

            while (ventas[i] < 0) {
                System.out.print("Ingrese ventas mayor o igual a 0 para: ");
                ventas[i] = entrada.nextDouble();
            }
           

            }
         for (int i = 0; i < ventas.length; i++) {
             
             reporte = String.format("%s\n%s $%.2f", reporte,dias[i], ventas[i]);
             
        }
         
         System.out.printf("%s\n",reporte);

    }

}
