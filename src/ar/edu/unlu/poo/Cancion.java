package ar.edu.unlu.poo;

public class Cancion {
    private String artista;
    private String titulo;
    private Double duracion;

    public Cancion(String artista, String titulo, Double duracion) {
        if(duracion <= 0.0){
            throw new DuracionInvalidaException("La cancion no puede durar 0 segundos o menos");
        }
        this.artista = artista;
        this.titulo = titulo;
        this.duracion = duracion;
    }

    public Double getDuracion() {
        return duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }
}