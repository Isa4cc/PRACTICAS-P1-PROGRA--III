package ejerciciosia;

public class ColaEjerc {
    char datos[];
    int frente;
    int fin;
    int capacidad;

    public ColaEjerc(int capacidad) {
        this.capacidad = capacidad;
        this.fin = -1;
        this.frente = 0;
        datos = new char[capacidad];
    }

    public boolean estaVacia() {
        return fin < frente;
    }

    public boolean estaLlena() {
        return fin == capacidad - 1;
    }

    public void enqueue(char valor) {
        if (estaLlena()) {
            System.out.println("La cola está llena. No se admiten más elementos.");
        } else {
            fin++;
            datos[fin] = valor;
        }
    }

    public char dequeue() {
        if (estaVacia()) {
            System.out.println("La cola está vacía.");
            return '\0';
        } else {
            char valor = datos[frente];
            frente++;
            return valor;
        }
    }

    public void mostrarCola() {
        while (estaVacia()) {
            for (int i = frente; i <= fin; i++) {
                System.out.println(datos[i]);
            }
        }
    }
}