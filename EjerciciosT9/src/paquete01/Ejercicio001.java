/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete01;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio001 {
    
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);
            
        int limite;
        int contador = 0;
        String marcas;
        String letrainicial;
        String mensajeFinal = ""; 
        
            System.out.println("Ingrese el limite para las marcas ingresadas");
            limite = entrada.nextInt();
            entrada.nextLine();
        
        String[] carros1 = new String [limite];
        
        while(contador < limite){
                System.out.println("Ingrese la marca de los carros");
                marcas = entrada.nextLine().trim();
                if (!marcas.isEmpty()){
                    letrainicial = marcas.substring(0,1).toUpperCase();
                    if (!letrainicial.equals("A")&&!letrainicial.equals("C")&&!letrainicial.equals("T")){
                        carros1[contador] = marcas;
                        contador++;
                    }else{
                    System.out.println("Marca no contabilizado (empieza con A,C,T).");
                }
                }
        }
        mensajeFinal = String.format("%sListado de marcas ingresas:\n",mensajeFinal);
        for (int i = 0;i < carros1.length; i++){
            mensajeFinal = String.format("%s%d. %s\n", mensajeFinal,(i+1),carros1[i]);
        }
            System.out.printf("\n%s",mensajeFinal);
}
    
}
