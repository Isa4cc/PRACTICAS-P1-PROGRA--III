public class Verificador {
    /** Declaración de atributos */
    private Pila pila;
    private Cola cola;

    /** constructores */
    public Verificador(int capacidad) {
        pila = new Pila(capacidad);
        cola = new Cola(capacidad);
    }

    /** Metodos getter y setter */
    public Pila getPila() {
        return pila;
    }

    public void setPila(Pila pila) {
        this.pila = pila;
    }

    public Cola getCola() {
        return cola;
    }

    public void setCola(Cola cola) {
        this.cola = cola;
    }

    /** Metodos propios de desarrollador */
    public void verificarPalindromo(String texto) {
        texto = texto.toLowerCase();
        texto = texto.replace(" ", "");
        for (int i = 0; i < texto.length(); i++) {
            pila.push(texto.charAt(i));
            cola.enqueue(texto.charAt(i));
        }

        while (!pila.estaVacia()) {
            if (pila.pop() != cola.dequeue()) {
                System.out.println("No es un palindromo");
                return;
            }
        }
        System.out.println("Es un palindromo");
    }

    public void verificarCapicua(String numero) {
        for (int i = 0; i < numero.length(); i++) {
            pila.push(numero.charAt(i));
            cola.enqueue(numero.charAt(i));
        }

        while (!pila.estaVacia()) {
            if (pila.pop() != cola.dequeue()) {
                System.out.println("No es un capicua");
                return;
            }
        }
        System.out.println("Es un capicua");
    }
}
