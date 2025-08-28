package co.edu.uniquindio.EjerciciosRecursividad;

import java.util.Scanner;

public class Recursiva2NumerosSuma {
    public static int productoRecursivo(int veces, int valor) {
        if (veces == 0) {
            return 0;
        }
        if (veces > 0)
            return valor + productoRecursivo(veces - 1, valor);
        else if (valor < 0)
            return -productoRecursivo(veces, -valor);
        return valor + productoRecursivo(valor, veces - 1);
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el valor que desea multiplicar: ");
        int valor = scanner.nextInt();

        System.out.println("Ingrese la cantidad de veces para multiplicarlo:");
        int veces = scanner.nextInt();

        System.out.println(productoRecursivo(veces, valor));

    }
}
