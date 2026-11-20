public class Main {
    public static void main(String[] args) {
        PlataformaStreaming plataforma = new PlataformaStreaming();
        //Creo los usuarios
        ObservadorVideo sofia = new Usuario("sofia_dev");
        ObservadorVideo lucas = new Usuario("lucas_gamer");
        ObservadorVideo marta = new Usuario("marta_cocina");
        //Suscribo a cada uno a distintos canales
        plataforma.suscribir("CanalJava", sofia);
        plataforma.suscribir("CanalJava", lucas);
        plataforma.suscribir("CanalRecetas", marta);
        plataforma.suscribir("CanalRecetas", sofia);
        //Sube video CanalJava: solo les llega a Sofía y Lucas
        plataforma.publicarVideo(new Video("CanalJava", "Patrón Observer en 10 minutos", "10:15"));
        //Sube video CanalRecetas: solo les llega a Marta y Sofía
        plataforma.publicarVideo(new Video("CanalRecetas", "Medialunas caseras", "14:30"));
        //Lucas cancela su suscripción a CanalJava
        plataforma.desuscribir("CanalJava", lucas);
        //Nuevo video en CanalJava: ahora solo le llega a Sofía
        plataforma.publicarVideo(new Video("CanalJava", "Introducción a Concurrencia", "18:00"));
    }
}