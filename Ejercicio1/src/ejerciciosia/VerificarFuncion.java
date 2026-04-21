package ejerciciosia;

public class VerificarFuncion {
    private PilaEjerc pila;
    private ColaEjerc cola;

    public VerificarFuncion(int capacidad) {
        pila = new PilaEjerc(capacidad);
        cola = new ColaEjerc(capacidad);
    }

    public PilaEjerc getPila() {
        return pila;
    }

    public void setPila(PilaEjerc pila) {
        this.pila = pila;
    }

    public ColaEjerc getCola() {
        return cola;
    }

    public void setCola(ColaEjerc cola) {
        this.cola = cola;
    }

    public void verificarPalindromo(String palabra) {
        palabra = palabra.toLowerCase();
        palabra = palabra.replace(" ", "");
        for (int i = 0; i < palabra.length(); i++) {
            cola.enqueue(palabra.charAt(i));
            pila.push(palabra.charAt(i));
        }
        while (!pila.estaVacia()) {
            if (pila.pop() != cola.dequeue()) {
                System.out.println("No es un palíndromo");
                return;
            }
        }
        System.out.println("Es un palindromo.");
    }

    public void verificarCapicua(String palabra) {
        for (int i = 0; i < palabra.length(); i++) {
            cola.enqueue(palabra.charAt(i));
            pila.push(palabra.charAt(i));
        }

        while (!pila.estaVacia()) {
            if (pila.pop() != cola.dequeue()) {
                System.out.println("No es un capicua");
                return;
            }
        }
        System.out.println("Es una capicua");
    }

}
