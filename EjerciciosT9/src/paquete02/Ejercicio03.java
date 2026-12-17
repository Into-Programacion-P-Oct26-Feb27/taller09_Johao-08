/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

/**
 *
 * @author reroes
 */
public class Ejercicio03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
<<<<<<< HEAD
=======
        int[] arreglo1 = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
>>>>>>> 44878344c7bb58f728358f162d6cdb237d61ab02
        
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int suma = 0;
        double media = 0;
        int[] elementos = new int[2];

        for (int i = 0; i < arreglo.length; i = i + 1) {
            suma = suma + arreglo[i];
        }

        media = (double) suma / arreglo.length;

        for (int i = 0; i < arreglo.length; i = i + 1) {
            if (media > arreglo[i]) {
                elementos[1] = elementos[1] + 1;
            } else if (media < arreglo[i]) {
                elementos[0] = elementos[0] + 1;
            }
        }

        System.out.printf("Los elementos arriba de la media aritmética son: %d%n"
                + "Los elementos por debajo de la media aritmética son: %d%n",
                elementos[0], elementos[1]);

}}
