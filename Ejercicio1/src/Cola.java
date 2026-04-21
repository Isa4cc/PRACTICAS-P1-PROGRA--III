public class Cola {
    /** Declaración de atributos */
    private char datos[];
    private int frente;
    private int fin;
    private int capacidad;

    /** Constructores */
    public Cola(int capacidad) {
        this.capacidad = capacidad;
        this.fin = -1;
        this.frente = 0;
        datos = new char[capacidad];
    }

    /** Metodos getter y setter */
    public char[] getDatos() {
        return datos;
    }

    public void setDatos(char[] datos) {
        this.datos = datos;
    }

    public int getFrente() {
        return frente;
    }

    public void setFrente(int frente) {
        this.frente = frente;
    }

    public int getFin() {
        return fin;
    }

    public void setFin(int fin) {
        this.fin = fin;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    /** Metodos propios de desarrollador */
    public boolean estaVacia() {
        return fin < frente;
    }

    public boolean estaLlena() {
        return fin == capacidad - 1;
    }

    public void enqueue(char valor) {
        if (estaLlena()) {
            System.out.println("Error: La cola esta llena");
        } else {
            fin++;
            datos[fin] = valor;
        }
    }

    public char dequeue() {
        if (estaVacia()) {
            System.out.println("Error: La cola esta vacia");
            return '\0';
        } else {
            char valor = datos[frente];
            frente++;
            return valor;
        }
    }

    public char peek() {
        if (estaVacia()) {
            System.out.println("Error: La cola esta vacia");
            return '\0';
        } else {
            return datos[frente];
        }
    }

    public void mostrarCola() {
        if (!estaVacia()) {
            System.out.println("Error: La cola esta vacia");
        } else {
            for (int i = frente; i <= fin; i++) {
                System.out.println(datos[i]);
            }
        }
    }
}
