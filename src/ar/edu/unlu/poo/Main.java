package ar.edu.unlu.poo;

public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        Cancion cancion1 = new Cancion("artista1","titulo1",1.0);
        Cancion cancion2 = new Cancion("artista2","titulo2",2.0);
        Cancion cancion3 = new Cancion("artista3","titulo3",3.0);

        try{
            Cancion cancionInvalida = new Cancion("artista","titulo",0.0);
        }catch(DuracionInvalidaException e){
            System.out.println("Error: " + e.getMessage());
        }

        if(playlist.estaVacia()){
            System.out.println("\nPlaylist vacia");
        }
        System.out.println("Cantidad de canciones: " + playlist.getCantidadCanciones());
        System.out.println("Duracion de la playlist: " + playlist.getDuracionTotal() + " segundos\n");

        try{
            playlist.reproducirSiguiente();
        }catch(PlaylistVaciaException e){
            System.out.println("Error: " + e.getMessage());
        }

        playlist.agregarCancion(cancion1);
        playlist.agregarCancion(cancion2);
        playlist.agregarCancion(cancion3);

        if(!playlist.estaVacia()){
            System.out.println("\nLa playlist tiene canciones");
        }
        System.out.println("Cantidad de canciones: " + playlist.getCantidadCanciones());
        System.out.println("Duracion de la playlist: " + playlist.getDuracionTotal() + " segundos\n");

        Cancion cancion = playlist.reproducirSiguiente();
        System.out.println("Reproduciendo: " + cancion.getTitulo() + " - " + cancion.getArtista());
        System.out.println("Cantidad de canciones: " + playlist.getCantidadCanciones());
        System.out.println("Duracion de la playlist: " + playlist.getDuracionTotal() + " segundos\n");

        cancion = playlist.reproducirSiguiente();
        System.out.println("Reproduciendo: " + cancion.getTitulo() + " - " + cancion.getArtista());
        System.out.println("Cantidad de canciones: " + playlist.getCantidadCanciones());
        System.out.println("Duracion de la playlist: " + playlist.getDuracionTotal() + " segundos");
    }
}
