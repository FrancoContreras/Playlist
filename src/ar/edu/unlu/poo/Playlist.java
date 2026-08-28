package ar.edu.unlu.poo;

public class Playlist {
    private NodoCancion cabeza;
    private Double duracionTotal;

    public Playlist() {
        duracionTotal = 0.0;
    }

    public void agregarCancion(Cancion nuevaCancion){
        if(nuevaCancion == null){
            throw new IllegalArgumentException("No se pueden agregar canciones nulas");
        }

        NodoCancion nuevoNodo = new NodoCancion(nuevaCancion);
        if(estaVacia()){
            cabeza = nuevoNodo;
        }
        else{
            NodoCancion actual = this.cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevoNodo);
        }
        duracionTotal += nuevaCancion.getDuracion();
    }

    public Cancion reproducirSiguiente(){
        if(estaVacia()){
            throw new PlaylistVaciaException("No se puede reproducir una playlist vacia");
        }
        Cancion cancion = cabeza.getCancion();
        cabeza = cabeza.getSiguiente();
        duracionTotal -= cancion.getDuracion();
        return cancion;
    }

    public Boolean estaVacia(){
        return cabeza == null;
    }

    public Double getDuracionTotal() {
        return duracionTotal;
    }

    public Integer getCantidadCanciones(){
        if (estaVacia()) {
            return 0;
        }
        Integer cantidadDeCanciones = 1;
        NodoCancion actual = this.cabeza;
        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
            cantidadDeCanciones++;
        }
        return cantidadDeCanciones;
    }
}
