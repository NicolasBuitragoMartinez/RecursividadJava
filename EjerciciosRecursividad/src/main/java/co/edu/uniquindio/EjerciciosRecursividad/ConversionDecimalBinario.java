package co.edu.uniquindio.EjerciciosRecursividad;

import java.util.Scanner;

public class ConversionDecimalBinario {
    public static int Conversion(int decimal){
        if (decimal == 0){
            return 0;
        }
        if (decimal > 0){
            return Integer.parseInt("" + (Conversion(decimal/2)) + decimal % 2);
        }
        return 2 % decimal;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el número en decimal para la conversión: ");
        int decimal = scanner.nextInt();

        System.out.println(Conversion(decimal));
    }
}
