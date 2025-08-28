package co.edu.uniquindio.EjerciciosRecursividad;

import java.util.Scanner;

public class SeriePandovan {
    public static int Pandovan(int n){
        if (n == 1){
            return 1;
        }
        if (n > 0) {
            return Pandovan(n - 1) + Pandovan(n - 2);
        }
        return n;
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la posición para calcular el termino de la serie de pandovan: ");
        int n = scanner.nextInt();

        System.out.println(Pandovan(n));
    }
}
