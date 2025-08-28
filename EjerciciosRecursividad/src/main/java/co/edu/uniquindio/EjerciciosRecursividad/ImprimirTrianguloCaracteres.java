package co.edu.uniquindio.EjerciciosRecursividad;

import java.util.Scanner;

public class ImprimirTrianguloCaracteres {
    public static String Caractares(int cantidad, String caracteres){
        if(cantidad == 0){
            return caracteres.repeat(-cantidad);
        }

        if(cantidad > 0){
            return "\n" + caracteres.repeat(cantidad) + (Caractares(cantidad - 1, caracteres));
        }
        return Caractares(cantidad, caracteres);
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de caracteres que desea que tenga la primera fila: ");
        int cantidad = scanner.nextInt();

        System.out.println("Ingrese el caracter que desea utilizar para el triangulo: ");
        String caracter = scanner.next();

        System.out.println(Caractares(cantidad, caracter));
    }
}
