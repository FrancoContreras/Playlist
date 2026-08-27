package ar.edu.unlu.poo;

public class Playlist {
    private NodoCancion primerNodo;
    private NodoCancion ultimoNodo;
    private Integer cantidadCanciones;
    private Double duracionTotal;

    public Playlist() {
        cantidadCanciones = 0;
        duracionTotal = 0.0;
    }

    public void agregarCancion(Cancion nuevaCancion){
        if(nuevaCancion == null){
            throw new IllegalArgumentException("No se pueden agregar canciones nulas");
        }

        if(cantidadCanciones == 0){
            primerNodo = new NodoCancion(nuevaCancion);
            ultimoNodo = primerNodo;
        }
        else{
            NodoCancion nuevoNodo = new NodoCancion(nuevaCancion);
            ultimoNodo.setSiguiente(nuevoNodo);
            ultimoNodo = nuevoNodo;
        }

        cantidadCanciones++;
        duracionTotal = duracionTotal + nuevaCancion.getDuracion();
    }

    public Cancion reproducirSiguiente(){
        if(cantidadCanciones == 0){
            throw new PlaylistVaciaException("No se puede reproducir una playlist vacia");
        }
        Cancion cancion = primerNodo.getCancion();
        primerNodo = primerNodo.getSiguiente();
        cantidadCanciones--;
        duracionTotal = duracionTotal - cancion.getDuracion();
        return cancion;
    }

    public Boolean estaVacia(){
        return cantidadCanciones == 0;
    }

    public Double getDuracionTotal() {
        return duracionTotal;
    }

    public Integer getCantidadCanciones(){
        return cantidadCanciones;
    }
}
