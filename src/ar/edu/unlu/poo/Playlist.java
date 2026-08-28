package ar.edu.unlu.poo;

public class Playlist {
    private NodoCancion cabeza;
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

        NodoCancion nuevoNodo = new NodoCancion(nuevaCancion);
        if(cantidadCanciones == 0){
            cabeza = nuevoNodo;
        }
        else{
            NodoCancion actual = this.cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevoNodo);
        }
        cantidadCanciones++;
        duracionTotal += nuevaCancion.getDuracion();
    }

    public Cancion reproducirSiguiente(){
        if(estaVacia()){
            throw new PlaylistVaciaException("No se puede reproducir una playlist vacia");
        }
        Cancion cancion = cabeza.getCancion();
        cabeza = cabeza.getSiguiente();
        cantidadCanciones--;
        duracionTotal -= cancion.getDuracion();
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
