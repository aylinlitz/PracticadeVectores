package segundosemestre1;

import java.util.Scanner;

public class Segundosemestre1 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        //declarar
        //int[] notas;
        //instanciar
        //notas = new int[4];

        /*notas[3] = 1s0;
        notas[2] = 5;
        notas[1] = 6;
        notas[0] = 7;*/
        //System.out.println("valor" + notas[3]);
        //obtiene la longitud registrada de notas
        int[] ventas = new int[7];
        int valorTotal = 0;
        int valorMaximo = 0;
        int ventaSuperior=0;
        double promedio=0.0;
        System.out.println("ingrese los valores de la venta");
        for (int i = 0; i < ventas.length; i++) {
            //System.out.println("valor" + notas[i]);
            ventas[i] = entrada.nextInt();
            valorTotal = valorTotal + ventas[i];
        }
        //imprime todos los valores de las muestras ingresadas
        for (int i = 1; i < ventas.length; i++) {
            System.out.println("venta" + i + ":" + ventas[i]);
        }
        for (int i = 0; i < ventas.length; i++) {
            if (ventas[i] > valorMaximo) {
                valorMaximo = ventas[i];
            }
        if (ventas[i]> promedio)
            ventaSuperior++;
        }
        
        //calcule el total vendido en la semana
        System.out.println("valor total:" + valorTotal);
        //promedio de ventas
        System.out.println("Pormedio ventas:" + valorTotal / ventas.length);
        //venta mayor y posicion que se encuentra
        System.out.println("Valor maximo:" + valorMaximo);
        //cuantos dias tuvieron ventas superioresal promedio 
        System.out.println("N° duas superor promedio:"+ventaSuperior);
    }
}
