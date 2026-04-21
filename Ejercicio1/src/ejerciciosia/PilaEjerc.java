package ejerciciosia;

public class PilaEjerc {
    public char datos[];
    public int cima;
    public int capacidad;

    public PilaEjerc(int capacidad) {
        this.capacidad = capacidad;
        this.cima = -1;
        this.datos = new char[capacidad];
    }

    public boolean estaVacia() {
        return cima == -1;
    }

    public boolean estaLlena() {
        return cima == capacidad - 1;
    }

    public void push(char valor) {
        if (estaLlena()) {
            System.out.println("Error: La pila esta llena");
        } else {
            cima++;
            datos[cima] = valor;
        }
    }

    public char pop() {
        if (estaVacia()) {
            System.out.println("Pila vacía..");
            return '\0';
        } else {
            char valor = datos[cima];
            cima--;
            return valor;
        }
    }

    public char peek() {
        if (estaVacia()) {
            System.out.println("Error: La pila esta vacia");
            return '\0';
        } else {
            return datos[cima];
        }
    }

    public void mostrarPila() {
        if (estaVacia()) {
            System.out.println("Error: La pila esta vacia");
        } else {
            for (int i = cima; i >= 0; i--) {
                System.out.println(datos[i]);
            }
        }
    }
}
