
/*
* Desarrolle un programa en Java que permita determinar si una cadena ingresada por el usuario
corresponde a:
• un palíndromo (texto): Un palíndromo es una palabra o frase que se lee igual de
izquierda a derecha que de derecha a izquierda, ignorando espacios y diferencias entre
mayúsculas y minúsculas. Por ejemplo: reconocer, radar, “La ruta natural”
• un capicúa (número): Un capicúa es un número que se lee igual de izquierda a derecha
que de derecha a izquierda.
* */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /** Instanciar las clases */
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese una cadena: ");
        String texto = sc.nextLine();
        Verificador verif = new Verificador(texto.length());
        if (!esNumero(texto)) {
            verif.verificarPalindromo(texto);
        } else {
            verif.verificarCapicua(texto);
        }
        sc.close();

    }

    public static boolean esNumero(String cadena) {
        for (int i = 0; i < cadena.length(); i++) {
            if (!Character.isDigit(cadena.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}