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
public class Ejercicio07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
         entrada.useLocale(Locale.US);

        double[] numeros = new double[10];
        double suma = 0;
        double promedio = 0;
        double diferencia = 0;
        String reporte = "";

        for (int i = 0; i < numeros.length; i = i + 1) {
            System.out.print("Ingrese el número: ");
            numeros[i] = entrada.nextDouble();
            suma = suma + numeros[i];
        }

        promedio = suma / numeros.length;

        reporte = String.format(
                "Promedio numérico: %.2f%n%n",
                promedio);

        for (int i = 0; i < numeros.length; i = i + 1) {
            diferencia = numeros[i] - promedio;
            reporte = String.format(Locale.US,
                    "%sNúmero: %.2f  Diferencia respecto al promedio: %.2f%n",
                    reporte, numeros[i], diferencia);
        }

        System.out.printf("%s",reporte);
    }

}
