public class Pila {

    /** Declaración de atributos */

    private char[] datos;
    private int cima;
    private int capacidad;

    /** Constructores */

    public Pila(int capacidad) {
        this.capacidad = capacidad;
        this.cima = -1;
        datos = new char[capacidad];
    }

    /** Métodos getter y setter */

    public char[] getDatos() {
        return datos;
    }

    public void setDatos(char[] datos) {
        this.datos = datos;
    }

    public int getCima() {
        return cima;
    }

    public void setCima(int cima) {
        this.cima = cima;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    /** Metodos propios de desarrollador */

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
            System.out.println("Error: La pila esta vacia");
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
