package ejerciciosia;

import java.util.Scanner;

/*Crea una clase Pila con arreglo de enteros que tenga:

Atributos: int[] datos, int cima, int capacidad
Constructor que reciba la capacidad
push(int valor), pop(), estaVacia(), estaLlena() */
public class Ejerc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa una palabra:");
        String palabra = sc.nextLine();
        VerificarFuncion verif = new VerificarFuncion(palabra.length());

        if (!esNumero(palabra)) {
            verif.verificarPalindromo(palabra);
        } else {
            verif.verificarCapicua(palabra);
        }

        sc.close();
    }

    public static boolean esNumero(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }

}
