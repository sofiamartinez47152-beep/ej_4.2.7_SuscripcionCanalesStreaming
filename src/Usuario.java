public class Usuario implements ObservadorVideo {
    private String nombreUsuario;
    public Usuario(String nombreUsuario){
        this.nombreUsuario = nombreUsuario;
    }
    @Override
    public void actualizar(Video video){
        //Simula la alerta emergente con los metadatos del video
        System.out.println("Alerta para " +nombreUsuario+ ": Nuevo video de '" +video.getIdCanal()+ "' - " +video.getTitulo()+ " (" +video.getDuracion()+ ")");
    }
}
