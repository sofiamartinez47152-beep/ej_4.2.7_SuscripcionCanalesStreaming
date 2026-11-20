//Guarda los metadatos del video que se le van a pasar a los usuarios
public class Video{
    private String idCanal;
    private String titulo;
    private String duracion;

    public Video(String idCanal, String titulo, String duracion){
        this.idCanal = idCanal;
        this.titulo = titulo;
        this.duracion = duracion;
    }
    public String getIdCanal(){
        return idCanal;
    }
    public String getTitulo(){
        return titulo;
    }
    public String getDuracion(){
        return duracion;
    }
}
