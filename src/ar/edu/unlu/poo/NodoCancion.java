package ar.edu.unlu.poo;

public class NodoCancion {
    private NodoCancion siguiente;
    private Cancion cancion;

    public NodoCancion(Cancion cancion) {
        this.cancion = cancion;
    }

    public Cancion getCancion() {
        return cancion;
    }

    public void setSiguiente(NodoCancion siguiente) {
        this.siguiente = siguiente;
    }

    public NodoCancion getSiguiente() {
        return siguiente;
    }
}
