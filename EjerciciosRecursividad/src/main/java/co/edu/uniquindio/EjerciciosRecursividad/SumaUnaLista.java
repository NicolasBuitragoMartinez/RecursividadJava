package co.edu.uniquindio.EjerciciosRecursividad;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SumaUnaLista {
    public static int SumaLista(List<Integer> lista){
        if (lista == null || lista.isEmpty()){
            return 0;
        }

        int i = 0;
        if (lista.size() > i + 1){
            return lista.get(i) + SumaLista(lista.subList(1, lista.size()));
        }
        return lista.get(i);
    }

    public static void main(String [] args){
        List<Integer> list = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        boolean salir = false;

        while(!salir){
            System.out.println("\n Opciones para asignar: ");
            System.out.println("1. Asginar valores a la lista: ");
            System.out.println("2. Calcular valores de la lista");
            System.out.println("3. Salir");

            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el valor para la lista: ");
                    int elemento = scanner.nextInt();
                    list.add(elemento);
                    System.out.println("Valor agregado a la lista.");
                    break;

                case 2:
                    System.out.println("La suma total de la lista es: " + SumaLista(list));
                    break;

                case 3:
                    salir = true ;
                    System.out.println("Saliendo... ");
                    break;
            }
        }
    }
}
